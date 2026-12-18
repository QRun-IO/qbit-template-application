/*
 * Copyright (c) 2022-2025 QRunIO, LLC
 * SPDX-License-Identifier: Apache-2.0
 */

package com.kingsrook.qbits.example.model;


import java.time.Instant;
import com.kingsrook.qqq.backend.core.model.data.QField;
import com.kingsrook.qqq.backend.core.model.data.QRecordEntity;
import com.kingsrook.qqq.backend.core.model.metadata.producers.annotations.QMetaDataProducingEntity;


/*******************************************************************************
 ** Example child entity demonstrating parent-child relationships.
 **
 ** This entity shows:
 ** - Foreign key relationship to parent entity
 ** - Conditional inclusion via config toggle
 *******************************************************************************/
@QMetaDataProducingEntity(produceTableMetaData = true, producePossibleValueSource = true)
public class ExampleChildEntity extends QRecordEntity
{
   public static final String TABLE_NAME = "exampleChildEntity";

   @QField(isPrimaryKey = true)
   private Integer id;

   @QField(isRequired = true, possibleValueSourceName = "exampleEntity")
   private Integer exampleEntityId;

   @QField(isRequired = true, maxLength = 100)
   private String name;

   @QField(maxLength = 500)
   private String description;

   @QField
   private Integer sortOrder;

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
   public ExampleChildEntity withId(Integer id)
   {
      this.id = id;
      return this;
   }


   /*******************************************************************************
    ** Set the example entity ID and return this instance.
    *******************************************************************************/
   public ExampleChildEntity withExampleEntityId(Integer exampleEntityId)
   {
      this.exampleEntityId = exampleEntityId;
      return this;
   }


   /*******************************************************************************
    ** Set the name and return this instance.
    *******************************************************************************/
   public ExampleChildEntity withName(String name)
   {
      this.name = name;
      return this;
   }


   /*******************************************************************************
    ** Set the description and return this instance.
    *******************************************************************************/
   public ExampleChildEntity withDescription(String description)
   {
      this.description = description;
      return this;
   }


   /*******************************************************************************
    ** Set the sort order and return this instance.
    *******************************************************************************/
   public ExampleChildEntity withSortOrder(Integer sortOrder)
   {
      this.sortOrder = sortOrder;
      return this;
   }


   /*******************************************************************************
    ** Set the is active and return this instance.
    *******************************************************************************/
   public ExampleChildEntity withIsActive(Boolean isActive)
   {
      this.isActive = isActive;
      return this;
   }


   /*******************************************************************************
    ** Set the create date and return this instance.
    *******************************************************************************/
   public ExampleChildEntity withCreateDate(Instant createDate)
   {
      this.createDate = createDate;
      return this;
   }


   /*******************************************************************************
    ** Set the modify date and return this instance.
    *******************************************************************************/
   public ExampleChildEntity withModifyDate(Instant modifyDate)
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
    ** Return the example entity ID.
    *******************************************************************************/
   public Integer getExampleEntityId()
   {
      return exampleEntityId;
   }

   /*******************************************************************************
    ** Set the exampleEntityId value when QQQ populates the record.
    *******************************************************************************/
   public void setExampleEntityId(Integer exampleEntityId)
   {
      this.exampleEntityId = exampleEntityId;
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
    ** Return the sort order.
    *******************************************************************************/
   public Integer getSortOrder()
   {
      return sortOrder;
   }

   /*******************************************************************************
    ** Set the sortOrder value when QQQ populates the record.
    *******************************************************************************/
   public void setSortOrder(Integer sortOrder)
   {
      this.sortOrder = sortOrder;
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
