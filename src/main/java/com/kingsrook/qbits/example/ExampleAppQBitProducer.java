/*
 * Copyright (c) 2022-2025 QRunIO, LLC
 * SPDX-License-Identifier: Apache-2.0
 */

package com.kingsrook.qbits.example;


import java.util.ArrayList;
import java.util.List;
import com.kingsrook.qbits.example.model.ExampleChildEntity;
import com.kingsrook.qbits.example.model.ExampleEntity;
import com.kingsrook.qqq.backend.core.exceptions.QException;
import com.kingsrook.qqq.backend.core.model.metadata.MetaDataProducerHelper;
import com.kingsrook.qqq.backend.core.model.metadata.MetaDataProducerInterface;
import com.kingsrook.qqq.backend.core.model.metadata.MetaDataProducerOutput;
import com.kingsrook.qqq.backend.core.model.metadata.QInstance;
import com.kingsrook.qqq.backend.core.model.metadata.layout.QAppMetaData;
import com.kingsrook.qqq.backend.core.model.metadata.layout.QAppSection;
import com.kingsrook.qqq.backend.core.model.metadata.layout.QIcon;
import com.kingsrook.qqq.backend.core.model.metadata.qbits.QBitMetaData;
import com.kingsrook.qqq.backend.core.model.metadata.qbits.QBitProducer;
import com.kingsrook.qqq.backend.core.model.metadata.qbits.SourceQBitAware;
import com.kingsrook.qqq.backend.core.model.metadata.tables.QTableMetaData;


/*******************************************************************************
 ** Producer for the Example Application QBit.
 **
 ** Application QBits produce:
 ** - QBitMetaData for identification
 ** - QAppSection for UI navigation (REQUIRED)
 ** - Tables, processes, widgets, and other metadata
 ** - Security configuration
 *******************************************************************************/
public class ExampleAppQBitProducer implements QBitProducer
{
   public static final String GROUP_ID    = "com.kingsrook.qbits";
   public static final String ARTIFACT_ID = "qbit-example-app";
   public static final String VERSION     = loadVersion();

   /*******************************************************************************
    ** Keep the installed version consistent with the Maven project.
    *******************************************************************************/
   private static String loadVersion()
   {
      try(var input = ExampleAppQBitProducer.class.getResourceAsStream("/example-app.properties"))
      {
         if(input == null)
         {
            throw new IllegalStateException("Missing example-app.properties. Build the template with Maven.");
         }
         var properties = new java.util.Properties();
         properties.load(input);
         String version = properties.getProperty("version");
         if(version == null || version.isBlank() || version.contains("${"))
         {
            throw new IllegalStateException("Missing or unfiltered Maven version");
         }
         return (version);
      }
      catch(java.io.IOException e)
      {
         throw new IllegalStateException("Cannot read example-app.properties", e);
      }
   }


   private ExampleAppQBitConfig config;



   /*******************************************************************************
    ** Produce the QBit metadata into the QInstance.
    *******************************************************************************/
   @Override
   public void produce(QInstance qInstance, String namespace) throws QException
   {
      if(config == null)
      {
         throw new QException("Supply an ExampleAppQBitConfig using withConfig");
      }
      var errors = new java.util.ArrayList<String>();
      config.validate(qInstance, errors);
      if(!errors.isEmpty())
      {
         throw new QException("Configuration errors: " + String.join(", ", errors));
      }

      QBitMetaData qBitMetaData = new QBitMetaData()
         .withGroupId(GROUP_ID)
         .withArtifactId(ARTIFACT_ID)
         .withVersion(VERSION)
         .withNamespace(namespace)
         .withConfig(config);
      qInstance.addQBit(qBitMetaData);

      /////////////////////////////////////////////////////////////////////////
      // Discover and produce all component metadata                         //
      /////////////////////////////////////////////////////////////////////////
      List<MetaDataProducerInterface<?>> producers =
         MetaDataProducerHelper.findProducers(getClass().getPackageName());

      for(MetaDataProducerInterface<?> producer : producers)
      {
         ///////////////////////////////////////////////////////////////////////
         // Skip disabled components                                         //
         ///////////////////////////////////////////////////////////////////////
         if(!isProducerEnabled(producer))
         {
            continue;
         }

         MetaDataProducerOutput output = producer.produce(qInstance);

         ///////////////////////////////////////////////////////////////////////
         // Apply table prefix if configured                                  //
         ///////////////////////////////////////////////////////////////////////
         if(output instanceof QTableMetaData table)
         {
            String prefixedName = config.applyPrefix(table.getName());
            table.setName(prefixedName);
            table.setBackendName(config.getBackendName());
         }
         else if(output instanceof com.kingsrook.qqq.backend.core.model.metadata.possiblevalues.QPossibleValueSource choices
            && choices.getTableName() != null && choices.getTableName().equals(choices.getName()))
         {
            String tableName = config.applyPrefix(choices.getTableName());
            choices.setName(tableName);
            choices.setTableName(tableName);
         }

         ///////////////////////////////////////////////////////////////////////
         if(output instanceof com.kingsrook.qqq.backend.core.model.metadata.processes.QProcessMetaData process
            && process.getTableName() != null)
         {
            process.setTableName(config.applyPrefix(process.getTableName()));
         }

         // Mark scope for all SourceQBitAware outputs                        //
         ///////////////////////////////////////////////////////////////////////
         if(output instanceof SourceQBitAware sqa)
         {
            sqa.setSourceQBitName(qBitMetaData.getName());
         }

         output.addSelfToInstance(qInstance);
      }

      /////////////////////////////////////////////////////////////////////////
      // Register QAppMetaData for UI navigation (REQUIRED for app QBits)    //
      /////////////////////////////////////////////////////////////////////////
      qInstance.addApp(produceApp(config, qBitMetaData.getName()));
   }



   /*******************************************************************************
    ** Produce the QAppMetaData for UI navigation.
    **
    ** This is REQUIRED for Application QBits - it defines how users navigate
    ** to the tables, processes, and widgets in the UI.
    *******************************************************************************/
   private QAppMetaData produceApp(ExampleAppQBitConfig config, String qbitName)
   {
      List<String> tables = new ArrayList<>();
      tables.add(config.applyPrefix(ExampleEntity.TABLE_NAME));

      if(Boolean.TRUE.equals(config.getEnableChildModule()))
      {
         tables.add(config.applyPrefix(ExampleChildEntity.TABLE_NAME));
      }

      QAppSection section = new QAppSection()
         .withName(config.applyPrefix("exampleSection"))
         .withLabel("Example Application")
         .withIcon(new QIcon().withName("dashboard"))
         .withTables(tables);

      return new QAppMetaData()
         .withName(config.applyPrefix("exampleApp"))
         .withLabel("Example Application")
         .withIcon(new QIcon().withName("dashboard"))
         .withSection(section);
   }



   /*******************************************************************************
    ** Check if a producer should be enabled based on configuration.
    *******************************************************************************/
   private boolean isProducerEnabled(MetaDataProducerInterface<?> producer)
   {
      /////////////////////////////////////////////////////////////////////////
      // Skip child entity if module disabled                                //
      /////////////////////////////////////////////////////////////////////////
      if(!Boolean.TRUE.equals(config.getEnableChildModule()))
      {
         if(producer.getSourceClass() == ExampleChildEntity.class)
         {
            return false;
         }
      }
      return true;
   }



   //////////////////////////////////////////////////////////////////////////////
   // Fluent setters                                                           //
   //////////////////////////////////////////////////////////////////////////////

   /*******************************************************************************
    ** Set the host configuration and return this producer.
    *******************************************************************************/
   public ExampleAppQBitProducer withConfig(ExampleAppQBitConfig config)
   {
      this.config = config;
      return this;
   }
}
