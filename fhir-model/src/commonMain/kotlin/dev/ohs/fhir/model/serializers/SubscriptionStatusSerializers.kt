/*
 * Copyright 2026 Open Health Stack Foundation
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *       http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

@file:Suppress(
  "RedundantVisibilityModifier",
  "PropertyName",
)
@file:OptIn(ExperimentalSerializationApi::class)

package dev.ohs.fhir.model.serializers

import dev.ohs.fhir.model.Canonical
import dev.ohs.fhir.model.Code
import dev.ohs.fhir.model.CodeableConcept
import dev.ohs.fhir.model.Coding
import dev.ohs.fhir.model.Element
import dev.ohs.fhir.model.Enumeration
import dev.ohs.fhir.model.Extension
import dev.ohs.fhir.model.FhirDateTime
import dev.ohs.fhir.model.FhirResourceSerializer
import dev.ohs.fhir.model.Instant
import dev.ohs.fhir.model.Integer64
import dev.ohs.fhir.model.Meta
import dev.ohs.fhir.model.Narrative
import dev.ohs.fhir.model.Reference
import dev.ohs.fhir.model.Resource
import dev.ohs.fhir.model.ResourcePolymorphicSerializer
import dev.ohs.fhir.model.String as ModelString
import dev.ohs.fhir.model.SubscriptionStatus
import dev.ohs.fhir.model.Uri
import dev.ohs.fhir.model.terminologies.SubscriptionNotificationType
import dev.ohs.fhir.model.terminologies.SubscriptionStatusCodes
import kotlin.Int
import kotlin.Long
import kotlin.OptIn
import kotlin.String as KotlinString
import kotlin.Suppress
import kotlin.collections.List
import kotlin.jvm.JvmField
import kotlinx.serialization.ExperimentalSerializationApi
import kotlinx.serialization.KSerializer
import kotlinx.serialization.builtins.ListSerializer
import kotlinx.serialization.descriptors.ClassSerialDescriptorBuilder
import kotlinx.serialization.descriptors.SerialDescriptor
import kotlinx.serialization.descriptors.listSerialDescriptor
import kotlinx.serialization.encoding.CompositeDecoder
import kotlinx.serialization.encoding.CompositeEncoder
import kotlinx.serialization.encoding.Decoder
import kotlinx.serialization.encoding.Encoder

internal object SubscriptionStatusNotificationEventSerializer :
  FhirSerializer<SubscriptionStatus.NotificationEvent> {
  override val descriptor: SerialDescriptor = buildDescriptor("NotificationEvent", this)

  @JvmField
  internal val listSerializer: KSerializer<List<SubscriptionStatus.NotificationEvent>> =
    ListSerializer(this)

  override fun buildDescriptor(b: ClassSerialDescriptorBuilder) {
    b.str("id")
    b.optionalElement("extension", ExtensionSerializer.listSerializer.descriptor)
    b.optionalElement("modifierExtension", ExtensionSerializer.listSerializer.descriptor)
    b.strPrim("eventNumber")
    b.optionalElement("triggerEvent", CodeableConceptSerializer.listSerializer.descriptor)
    b.strPrim("timestamp")
    b.optionalElement("focus", ReferenceSerializer.descriptor)
    b.optionalElement("additionalContext", ReferenceSerializer.listSerializer.descriptor)
    b.optionalElement(
      "relatedQuery",
      SubscriptionStatusNotificationEventRelatedQuerySerializer.listSerializer.descriptor,
    )
    b.optionalElement(
      "authorizationHint",
      SubscriptionStatusNotificationEventAuthorizationHintSerializer.listSerializer.descriptor,
    )
  }

  override fun deserialize(decoder: Decoder): SubscriptionStatus.NotificationEvent {
    val descriptor = this.descriptor
    val compositeDecoder = decoder.beginStructure(descriptor)
    var id: KotlinString? = null
    var extension: List<Extension>? = null
    var modifierExtension: List<Extension>? = null
    var eventNumber: Long? = null
    var _eventNumber: Element? = null
    var triggerEvent: List<CodeableConcept>? = null
    var timestamp: FhirDateTime? = null
    var _timestamp: Element? = null
    var focus: Reference? = null
    var additionalContext: List<Reference>? = null
    var relatedQuery: List<SubscriptionStatus.NotificationEvent.RelatedQuery>? = null
    var authorizationHint: List<SubscriptionStatus.NotificationEvent.AuthorizationHint>? = null
    while (true) {
      when (val i = compositeDecoder.decodeElementIndex(descriptor)) {
        0 -> id = compositeDecoder.decodeStringElement(descriptor, i)
        1 ->
          extension =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              ExtensionSerializer.listSerializer,
              null,
            )
        2 ->
          modifierExtension =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              ExtensionSerializer.listSerializer,
              null,
            )
        3 -> eventNumber = compositeDecoder.decodeStringElement(descriptor, i).toLong()
        4 ->
          _eventNumber =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              ElementSerializer,
              null,
            )
        5 ->
          triggerEvent =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              CodeableConceptSerializer.listSerializer,
              null,
            )
        6 ->
          timestamp = FhirDateTime.fromString(compositeDecoder.decodeStringElement(descriptor, i))
        7 ->
          _timestamp =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              ElementSerializer,
              null,
            )
        8 ->
          focus =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              ReferenceSerializer,
              null,
            )
        9 ->
          additionalContext =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              ReferenceSerializer.listSerializer,
              null,
            )
        10 ->
          relatedQuery =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              SubscriptionStatusNotificationEventRelatedQuerySerializer.listSerializer,
              null,
            )
        11 ->
          authorizationHint =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              SubscriptionStatusNotificationEventAuthorizationHintSerializer.listSerializer,
              null,
            )
        CompositeDecoder.DECODE_DONE -> break
        else -> unknownIndex(descriptor, i)
      }
    }
    compositeDecoder.endStructure(descriptor)
    return SubscriptionStatus.NotificationEvent(
      id = id,
      extension = listOrEmpty(extension),
      modifierExtension = listOrEmpty(modifierExtension),
      eventNumber =
        required(
          Integer64.of(eventNumber, _eventNumber),
          "SubscriptionStatus.NotificationEvent",
          "eventNumber",
        ),
      triggerEvent = listOrEmpty(triggerEvent),
      timestamp = Instant.of(timestamp, _timestamp),
      focus = focus,
      additionalContext = listOrEmpty(additionalContext),
      relatedQuery = listOrEmpty(relatedQuery),
      authorizationHint = listOrEmpty(authorizationHint),
    )
  }

  override fun serialize(encoder: Encoder, `value`: SubscriptionStatus.NotificationEvent) {
    val descriptor = this.descriptor
    val compositeEncoder = encoder.beginStructure(descriptor)
    compositeEncoder.encodeStringIfNotNull(descriptor, 0, value.id)
    compositeEncoder.encodeListIfNotEmpty(
      descriptor,
      1,
      ExtensionSerializer.listSerializer,
      value.extension,
    )
    compositeEncoder.encodeListIfNotEmpty(
      descriptor,
      2,
      ExtensionSerializer.listSerializer,
      value.modifierExtension,
    )
    compositeEncoder.encodeStringIfNotNull(descriptor, 3, value.eventNumber.value?.toString())
    compositeEncoder.encodeElementIfNotNull(descriptor, 4, value.eventNumber)
    compositeEncoder.encodeListIfNotEmpty(
      descriptor,
      5,
      CodeableConceptSerializer.listSerializer,
      value.triggerEvent,
    )
    compositeEncoder.encodeStringIfNotNull(descriptor, 6, value.timestamp?.value?.toString())
    compositeEncoder.encodeElementIfNotNull(descriptor, 7, value.timestamp)
    compositeEncoder.encodeSerializableIfNotNull(descriptor, 8, ReferenceSerializer, value.focus)
    compositeEncoder.encodeListIfNotEmpty(
      descriptor,
      9,
      ReferenceSerializer.listSerializer,
      value.additionalContext,
    )
    compositeEncoder.encodeListIfNotEmpty(
      descriptor,
      10,
      SubscriptionStatusNotificationEventRelatedQuerySerializer.listSerializer,
      value.relatedQuery,
    )
    compositeEncoder.encodeListIfNotEmpty(
      descriptor,
      11,
      SubscriptionStatusNotificationEventAuthorizationHintSerializer.listSerializer,
      value.authorizationHint,
    )
    compositeEncoder.endStructure(descriptor)
  }
}

internal object SubscriptionStatusNotificationEventRelatedQuerySerializer :
  FhirSerializer<SubscriptionStatus.NotificationEvent.RelatedQuery> {
  override val descriptor: SerialDescriptor = buildDescriptor("RelatedQuery", this)

  @JvmField
  internal val listSerializer:
    KSerializer<List<SubscriptionStatus.NotificationEvent.RelatedQuery>> =
    ListSerializer(this)

  override fun buildDescriptor(b: ClassSerialDescriptorBuilder) {
    b.str("id")
    b.optionalElement("extension", ExtensionSerializer.listSerializer.descriptor)
    b.optionalElement("modifierExtension", ExtensionSerializer.listSerializer.descriptor)
    b.optionalElement("queryType", CodingSerializer.descriptor)
    b.strPrim("query")
  }

  override fun deserialize(decoder: Decoder): SubscriptionStatus.NotificationEvent.RelatedQuery {
    val descriptor = this.descriptor
    val compositeDecoder = decoder.beginStructure(descriptor)
    var id: KotlinString? = null
    var extension: List<Extension>? = null
    var modifierExtension: List<Extension>? = null
    var queryType: Coding? = null
    var query: KotlinString? = null
    var _query: Element? = null
    while (true) {
      when (val i = compositeDecoder.decodeElementIndex(descriptor)) {
        0 -> id = compositeDecoder.decodeStringElement(descriptor, i)
        1 ->
          extension =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              ExtensionSerializer.listSerializer,
              null,
            )
        2 ->
          modifierExtension =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              ExtensionSerializer.listSerializer,
              null,
            )
        3 ->
          queryType =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              CodingSerializer,
              null,
            )
        4 -> query = compositeDecoder.decodeStringElement(descriptor, i)
        5 ->
          _query =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              ElementSerializer,
              null,
            )
        CompositeDecoder.DECODE_DONE -> break
        else -> unknownIndex(descriptor, i)
      }
    }
    compositeDecoder.endStructure(descriptor)
    return SubscriptionStatus.NotificationEvent.RelatedQuery(
      id = id,
      extension = listOrEmpty(extension),
      modifierExtension = listOrEmpty(modifierExtension),
      queryType = queryType,
      query =
        required(
          ModelString.of(query, _query),
          "SubscriptionStatus.NotificationEvent.RelatedQuery",
          "query",
        ),
    )
  }

  override fun serialize(
    encoder: Encoder,
    `value`: SubscriptionStatus.NotificationEvent.RelatedQuery,
  ) {
    val descriptor = this.descriptor
    val compositeEncoder = encoder.beginStructure(descriptor)
    compositeEncoder.encodeStringIfNotNull(descriptor, 0, value.id)
    compositeEncoder.encodeListIfNotEmpty(
      descriptor,
      1,
      ExtensionSerializer.listSerializer,
      value.extension,
    )
    compositeEncoder.encodeListIfNotEmpty(
      descriptor,
      2,
      ExtensionSerializer.listSerializer,
      value.modifierExtension,
    )
    compositeEncoder.encodeSerializableIfNotNull(descriptor, 3, CodingSerializer, value.queryType)
    compositeEncoder.encodeStringIfNotNull(descriptor, 4, value.query.value)
    compositeEncoder.encodeElementIfNotNull(descriptor, 5, value.query)
    compositeEncoder.endStructure(descriptor)
  }
}

internal object SubscriptionStatusNotificationEventAuthorizationHintSerializer :
  FhirSerializer<SubscriptionStatus.NotificationEvent.AuthorizationHint> {
  override val descriptor: SerialDescriptor = buildDescriptor("AuthorizationHint", this)

  @JvmField
  internal val listSerializer:
    KSerializer<List<SubscriptionStatus.NotificationEvent.AuthorizationHint>> =
    ListSerializer(this)

  override fun buildDescriptor(b: ClassSerialDescriptorBuilder) {
    b.str("id")
    b.optionalElement("extension", ExtensionSerializer.listSerializer.descriptor)
    b.optionalElement("modifierExtension", ExtensionSerializer.listSerializer.descriptor)
    b.optionalElement("authorizationType", CodingSerializer.descriptor)
    b.strPrim("value")
  }

  override fun deserialize(
    decoder: Decoder
  ): SubscriptionStatus.NotificationEvent.AuthorizationHint {
    val descriptor = this.descriptor
    val compositeDecoder = decoder.beginStructure(descriptor)
    var id: KotlinString? = null
    var extension: List<Extension>? = null
    var modifierExtension: List<Extension>? = null
    var authorizationType: Coding? = null
    var `value`: KotlinString? = null
    var _value: Element? = null
    while (true) {
      when (val i = compositeDecoder.decodeElementIndex(descriptor)) {
        0 -> id = compositeDecoder.decodeStringElement(descriptor, i)
        1 ->
          extension =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              ExtensionSerializer.listSerializer,
              null,
            )
        2 ->
          modifierExtension =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              ExtensionSerializer.listSerializer,
              null,
            )
        3 ->
          authorizationType =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              CodingSerializer,
              null,
            )
        4 -> `value` = compositeDecoder.decodeStringElement(descriptor, i)
        5 ->
          _value =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              ElementSerializer,
              null,
            )
        CompositeDecoder.DECODE_DONE -> break
        else -> unknownIndex(descriptor, i)
      }
    }
    compositeDecoder.endStructure(descriptor)
    return SubscriptionStatus.NotificationEvent.AuthorizationHint(
      id = id,
      extension = listOrEmpty(extension),
      modifierExtension = listOrEmpty(modifierExtension),
      authorizationType =
        required(
          authorizationType,
          "SubscriptionStatus.NotificationEvent.AuthorizationHint",
          "authorizationType",
        ),
      `value` = ModelString.of(`value`, _value),
    )
  }

  override fun serialize(
    encoder: Encoder,
    `value`: SubscriptionStatus.NotificationEvent.AuthorizationHint,
  ) {
    val descriptor = this.descriptor
    val compositeEncoder = encoder.beginStructure(descriptor)
    compositeEncoder.encodeStringIfNotNull(descriptor, 0, value.id)
    compositeEncoder.encodeListIfNotEmpty(
      descriptor,
      1,
      ExtensionSerializer.listSerializer,
      value.extension,
    )
    compositeEncoder.encodeListIfNotEmpty(
      descriptor,
      2,
      ExtensionSerializer.listSerializer,
      value.modifierExtension,
    )
    compositeEncoder.encodeSerializableElement(
      descriptor,
      3,
      CodingSerializer,
      value.authorizationType,
    )
    compositeEncoder.encodeStringIfNotNull(descriptor, 4, value.`value`?.value)
    compositeEncoder.encodeElementIfNotNull(descriptor, 5, value.`value`)
    compositeEncoder.endStructure(descriptor)
  }
}

internal object SubscriptionStatusSerializer : FhirResourceSerializer<SubscriptionStatus> {
  override val descriptor: SerialDescriptor = buildResourceDescriptor("SubscriptionStatus")

  override fun buildDescriptor(b: ClassSerialDescriptorBuilder) {
    b.str("id")
    b.optionalElement("meta", MetaSerializer.descriptor)
    b.strPrim("implicitRules")
    b.strPrim("language")
    b.optionalElement("text", NarrativeSerializer.descriptor)
    b.optionalElement(
      "contained",
      listSerialDescriptor(lazyDescriptor(LazyDescriptorId.ResourcePolymorphicSerializer)),
    )
    b.optionalElement("extension", ExtensionSerializer.listSerializer.descriptor)
    b.optionalElement("modifierExtension", ExtensionSerializer.listSerializer.descriptor)
    b.strPrim("status")
    b.strPrim("type")
    b.strPrim("eventsSinceSubscriptionStart")
    b.optionalElement(
      "notificationEvent",
      SubscriptionStatusNotificationEventSerializer.listSerializer.descriptor,
    )
    b.optionalElement("subscription", ReferenceSerializer.descriptor)
    b.strPrim("topic")
    b.optionalElement("error", CodeableConceptSerializer.listSerializer.descriptor)
  }

  override fun deserializeInternal(
    compositeDecoder: CompositeDecoder,
    descriptor: SerialDescriptor,
    descriptorOffset: Int,
  ): SubscriptionStatus {
    var id: KotlinString? = null
    var meta: Meta? = null
    var implicitRules: KotlinString? = null
    var _implicitRules: Element? = null
    var language: KotlinString? = null
    var _language: Element? = null
    var text: Narrative? = null
    var contained: List<Resource>? = null
    var extension: List<Extension>? = null
    var modifierExtension: List<Extension>? = null
    var status: SubscriptionStatusCodes? = null
    var _status: Element? = null
    var type: SubscriptionNotificationType? = null
    var _type: Element? = null
    var eventsSinceSubscriptionStart: Long? = null
    var _eventsSinceSubscriptionStart: Element? = null
    var notificationEvent: List<SubscriptionStatus.NotificationEvent>? = null
    var subscription: Reference? = null
    var topic: KotlinString? = null
    var _topic: Element? = null
    var error: List<CodeableConcept>? = null
    while (true) {
      val i = compositeDecoder.decodeElementIndex(descriptor)
      if (i == CompositeDecoder.DECODE_DONE) break
      when (i - descriptorOffset) {
        -1 -> compositeDecoder.decodeStringElement(descriptor, i)
        0 -> id = compositeDecoder.decodeStringElement(descriptor, i)
        1 ->
          meta =
            compositeDecoder.decodeNullableSerializableElement(descriptor, i, MetaSerializer, null)
        2 -> implicitRules = compositeDecoder.decodeStringElement(descriptor, i)
        3 ->
          _implicitRules =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              ElementSerializer,
              null,
            )
        4 -> language = compositeDecoder.decodeStringElement(descriptor, i)
        5 ->
          _language =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              ElementSerializer,
              null,
            )
        6 ->
          text =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              NarrativeSerializer,
              null,
            )
        7 ->
          contained =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              ResourcePolymorphicSerializer.listSerializer,
              null,
            )
        8 ->
          extension =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              ExtensionSerializer.listSerializer,
              null,
            )
        9 ->
          modifierExtension =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              ExtensionSerializer.listSerializer,
              null,
            )
        10 ->
          status =
            SubscriptionStatusCodes.fromCode(compositeDecoder.decodeStringElement(descriptor, i))
        11 ->
          _status =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              ElementSerializer,
              null,
            )
        12 ->
          type =
            SubscriptionNotificationType.fromCode(
              compositeDecoder.decodeStringElement(descriptor, i)
            )
        13 ->
          _type =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              ElementSerializer,
              null,
            )
        14 ->
          eventsSinceSubscriptionStart =
            compositeDecoder.decodeStringElement(descriptor, i).toLong()
        15 ->
          _eventsSinceSubscriptionStart =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              ElementSerializer,
              null,
            )
        16 ->
          notificationEvent =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              SubscriptionStatusNotificationEventSerializer.listSerializer,
              null,
            )
        17 ->
          subscription =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              ReferenceSerializer,
              null,
            )
        18 -> topic = compositeDecoder.decodeStringElement(descriptor, i)
        19 ->
          _topic =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              ElementSerializer,
              null,
            )
        20 ->
          error =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              CodeableConceptSerializer.listSerializer,
              null,
            )
        else -> unknownIndex(descriptor, i)
      }
    }
    return SubscriptionStatus(
      id = id,
      meta = meta,
      implicitRules = Uri.of(implicitRules, _implicitRules),
      language = Code.of(language, _language),
      text = text,
      contained = listOrEmpty(contained),
      extension = listOrEmpty(extension),
      modifierExtension = listOrEmpty(modifierExtension),
      status = Enumeration.of(status, _status),
      type = required(Enumeration.of(type, _type), "SubscriptionStatus", "type"),
      eventsSinceSubscriptionStart =
        Integer64.of(eventsSinceSubscriptionStart, _eventsSinceSubscriptionStart),
      notificationEvent = listOrEmpty(notificationEvent),
      subscription = required(subscription, "SubscriptionStatus", "subscription"),
      topic = Canonical.of(topic, _topic),
      error = listOrEmpty(error),
    )
  }

  override fun serializeInternal(
    compositeEncoder: CompositeEncoder,
    descriptor: SerialDescriptor,
    descriptorOffset: Int,
    `value`: SubscriptionStatus,
  ) {
    compositeEncoder.encodeStringIfNotNull(descriptor, 0 + descriptorOffset, value.id)
    compositeEncoder.encodeSerializableIfNotNull(
      descriptor,
      1 + descriptorOffset,
      MetaSerializer,
      value.meta,
    )
    compositeEncoder.encodeStringIfNotNull(
      descriptor,
      2 + descriptorOffset,
      value.implicitRules?.value,
    )
    compositeEncoder.encodeElementIfNotNull(descriptor, 3 + descriptorOffset, value.implicitRules)
    compositeEncoder.encodeStringIfNotNull(descriptor, 4 + descriptorOffset, value.language?.value)
    compositeEncoder.encodeElementIfNotNull(descriptor, 5 + descriptorOffset, value.language)
    compositeEncoder.encodeSerializableIfNotNull(
      descriptor,
      6 + descriptorOffset,
      NarrativeSerializer,
      value.text,
    )
    compositeEncoder.encodeListIfNotEmpty(
      descriptor,
      7 + descriptorOffset,
      ResourcePolymorphicSerializer.listSerializer,
      value.contained,
    )
    compositeEncoder.encodeListIfNotEmpty(
      descriptor,
      8 + descriptorOffset,
      ExtensionSerializer.listSerializer,
      value.extension,
    )
    compositeEncoder.encodeListIfNotEmpty(
      descriptor,
      9 + descriptorOffset,
      ExtensionSerializer.listSerializer,
      value.modifierExtension,
    )
    compositeEncoder.encodeStringIfNotNull(
      descriptor,
      10 + descriptorOffset,
      value.status?.value?.code,
    )
    compositeEncoder.encodeElementIfNotNull(descriptor, 11 + descriptorOffset, value.status)
    compositeEncoder.encodeStringIfNotNull(
      descriptor,
      12 + descriptorOffset,
      value.type.value?.code,
    )
    compositeEncoder.encodeElementIfNotNull(descriptor, 13 + descriptorOffset, value.type)
    compositeEncoder.encodeStringIfNotNull(
      descriptor,
      14 + descriptorOffset,
      value.eventsSinceSubscriptionStart?.value?.toString(),
    )
    compositeEncoder.encodeElementIfNotNull(
      descriptor,
      15 + descriptorOffset,
      value.eventsSinceSubscriptionStart,
    )
    compositeEncoder.encodeListIfNotEmpty(
      descriptor,
      16 + descriptorOffset,
      SubscriptionStatusNotificationEventSerializer.listSerializer,
      value.notificationEvent,
    )
    compositeEncoder.encodeSerializableElement(
      descriptor,
      17 + descriptorOffset,
      ReferenceSerializer,
      value.subscription,
    )
    compositeEncoder.encodeStringIfNotNull(descriptor, 18 + descriptorOffset, value.topic?.value)
    compositeEncoder.encodeElementIfNotNull(descriptor, 19 + descriptorOffset, value.topic)
    compositeEncoder.encodeListIfNotEmpty(
      descriptor,
      20 + descriptorOffset,
      CodeableConceptSerializer.listSerializer,
      value.error,
    )
  }
}
