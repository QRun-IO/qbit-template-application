/*
 * Copyright (c) 2022-2025 QRunIO, LLC
 * SPDX-License-Identifier: Apache-2.0
 */

package com.kingsrook.qbits.example.model;


import java.time.Instant;
import com.kingsrook.qqq.backend.core.model.data.QField;
import com.kingsrook.qqq.backend.core.model.data.QRecord;
import com.kingsrook.qqq.backend.core.model.data.QRecordEntity;
import com.kingsrook.qqq.backend.core.model.metadata.producers.annotations.QMetaDataProducingEntity;


/*******************************************************************************
 ** Example entity for an Application QBit.
 **
 ** This entity demonstrates:
 ** - Standard QQQ entity patterns
 ** - PossibleValueSource generation
 ** - Fields with various types and constraints
 *******************************************************************************/
@QMetaDataProducingEntity(produceTableMetaData = true, producePossibleValueSource = true)
public class ExampleEntity extends QRecordEntity
{
   public static final String TABLE_NAME = "exampleEntity";

   @QField(isPrimaryKey = true)
   private Integer id;

   @QField(isRequired = true, maxLength = 100)
   private String name;

   @QField(maxLength = 500)
   private String description;

   @QField(label = "Status")
   private String status;

   @QField
   private Boolean isActive = true;

   @QField
   private Instant createDate;

   @QField
   private Instant modifyDate;



   //////////////////////////////////////////////////////////////////////////////
   // Fluent setters                                                           //
   //////////////////////////////////////////////////////////////////////////////

   /*******************************************************************************
    ** Set the ID and return this instance.
    *******************************************************************************/
   public ExampleEntity withId(Integer id)
   {
      this.id = id;
      return this;
   }


   /*******************************************************************************
    ** Set the name and return this instance.
    *******************************************************************************/
   public ExampleEntity withName(String name)
   {
      this.name = name;
      return this;
   }


   /*******************************************************************************
    ** Set the description and return this instance.
    *******************************************************************************/
   public ExampleEntity withDescription(String description)
   {
      this.description = description;
      return this;
   }


   /*******************************************************************************
    ** Set the status and return this instance.
    *******************************************************************************/
   public ExampleEntity withStatus(String status)
   {
      this.status = status;
      return this;
   }


   /*******************************************************************************
    ** Set the is active and return this instance.
    *******************************************************************************/
   public ExampleEntity withIsActive(Boolean isActive)
   {
      this.isActive = isActive;
      return this;
   }


   /*******************************************************************************
    ** Set the create date and return this instance.
    *******************************************************************************/
   public ExampleEntity withCreateDate(Instant createDate)
   {
      this.createDate = createDate;
      return this;
   }


   /*******************************************************************************
    ** Set the modify date and return this instance.
    *******************************************************************************/
   public ExampleEntity withModifyDate(Instant modifyDate)
   {
      this.modifyDate = modifyDate;
      return this;
   }



   //////////////////////////////////////////////////////////////////////////////
   // Getters                                                                  //
   //////////////////////////////////////////////////////////////////////////////

   /*******************************************************************************
    ** Return the ID.
    *******************************************************************************/
   public Integer getId()
   {
      return id;
   }

   /*******************************************************************************
    ** Set the id value when QQQ populates the record.
    *******************************************************************************/
   public void setId(Integer id)
   {
      this.id = id;
   }


   /*******************************************************************************
    ** Return the name.
    *******************************************************************************/
   public String getName()
   {
      return name;
   }

   /*******************************************************************************
    ** Set the name value when QQQ populates the record.
    *******************************************************************************/
   public void setName(String name)
   {
      this.name = name;
   }


   /*******************************************************************************
    ** Return the description.
    *******************************************************************************/
   public String getDescription()
   {
      return description;
   }

   /*******************************************************************************
    ** Set the description value when QQQ populates the record.
    *******************************************************************************/
   public void setDescription(String description)
   {
      this.description = description;
   }


   /*******************************************************************************
    ** Return the status.
    *******************************************************************************/
   public String getStatus()
   {
      return status;
   }

   /*******************************************************************************
    ** Set the status value when QQQ populates the record.
    *******************************************************************************/
   public void setStatus(String status)
   {
      this.status = status;
   }


   /*******************************************************************************
    ** Return the is active.
    *******************************************************************************/
   public Boolean getIsActive()
   {
      return isActive;
   }

   /*******************************************************************************
    ** Set the isActive value when QQQ populates the record.
    *******************************************************************************/
   public void setIsActive(Boolean isActive)
   {
      this.isActive = isActive;
   }


   /*******************************************************************************
    ** Return the create date.
    *******************************************************************************/
   public Instant getCreateDate()
   {
      return createDate;
   }

   /*******************************************************************************
    ** Set the createDate value when QQQ populates the record.
    *******************************************************************************/
   public void setCreateDate(Instant createDate)
   {
      this.createDate = createDate;
   }


   /*******************************************************************************
    ** Return the modify date.
    *******************************************************************************/
   public Instant getModifyDate()
   {
      return modifyDate;
   }

   /*******************************************************************************
    ** Set the modifyDate value when QQQ populates the record.
    *******************************************************************************/
   public void setModifyDate(Instant modifyDate)
   {
      this.modifyDate = modifyDate;
   }
}
