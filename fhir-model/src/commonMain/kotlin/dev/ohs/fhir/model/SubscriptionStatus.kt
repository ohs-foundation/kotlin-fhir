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

package dev.ohs.fhir.model

import dev.ohs.fhir.model.serializers.SubscriptionStatusNotificationEventAuthorizationHintSerializer
import dev.ohs.fhir.model.serializers.SubscriptionStatusNotificationEventRelatedQuerySerializer
import dev.ohs.fhir.model.serializers.SubscriptionStatusNotificationEventSerializer
import dev.ohs.fhir.model.serializers.SubscriptionStatusSerializer
import dev.ohs.fhir.model.terminologies.SubscriptionNotificationType
import dev.ohs.fhir.model.terminologies.SubscriptionStatusCodes
import kotlin.Suppress
import kotlin.collections.List
import kotlin.collections.MutableList
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * The SubscriptionStatus resource describes the state of a Subscription during notifications. It is
 * not persisted.
 */
@Serializable(with = SubscriptionStatusSerializer::class)
@SerialName("SubscriptionStatus")
public data class SubscriptionStatus(
  /**
   * The logical id of the resource, as used in the URL for the resource. Once assigned, this value
   * never changes.
   *
   * Within the context of the FHIR RESTful interactions, the resource has an id except for cases
   * like the create and conditional update. Otherwise, the use of the resource id depends on the
   * given use case.
   */
  override val id: kotlin.String? = null,
  /**
   * The metadata about the resource. This is content that is maintained by the infrastructure.
   * Changes to the content might not always be associated with version changes to the resource.
   */
  override val meta: Meta? = null,
  /**
   * A reference to a set of rules that were followed when the resource was constructed, and which
   * must be understood when processing the content. Often, this is a reference to an implementation
   * guide that defines the special rules along with other profiles etc. For DomainResources, if
   * more than one implicitRules policy applies, additional policies may be conveyed using the
   * [additionalImplicitRules](https://build.fhir.org/ig/HL7/fhir-extensions/StructureDefinition-additionalImplicitRules.html)
   * extension.
   *
   * Asserting this rule set restricts the content to be only understood by a limited set of trading
   * partners. This inherently limits the usefulness of the data in the long term. However, the
   * existing health eco-system is highly fractured, and not yet ready to define, collect, and
   * exchange data in a generally computable sense. Wherever possible, implementers and/or
   * specification writers should avoid using this element. Often, when used, the URL is a reference
   * to an implementation guide that defines these special rules as part of its narrative along with
   * other profiles, value sets, etc.
   */
  override val implicitRules: Uri? = null,
  /**
   * The base language in which the resource is written.
   *
   * Language is provided to support indexing and accessibility (typically, services such as text to
   * speech use the language tag). The html language tag in the narrative applies to the narrative.
   * The language tag on the resource may be used to specify the language of other presentations
   * generated from the data in the resource. Not all the content has to be in the base language.
   * The Resource.language should not be assumed to apply to the narrative automatically. If a
   * language is specified, it should it also be specified on the div element in the html (see rules
   * in HTML5 for information about the relationship between xml:lang and the html lang attribute).
   */
  override val language: Code? = null,
  /**
   * A human-readable narrative that contains a summary of the resource and can be used to represent
   * the content of the resource to a human. The narrative need not encode all the structured data,
   * but is required to contain sufficient detail to make it "clinically safe" for a human to just
   * read the narrative. Resource definitions may define what content should be represented in the
   * narrative to ensure clinical safety.
   *
   * Contained resources do not have a narrative. Resources that are not contained SHOULD have a
   * narrative. In some cases, a resource may only have text with little or no additional discrete
   * data (as long as all minOccurs=1 elements are satisfied). This may be necessary for data from
   * legacy systems where information is captured as a "text blob" or where text is additionally
   * entered raw or narrated and encoded information is added later.
   */
  override val text: Narrative? = null,
  /**
   * These resources do not have an independent existence apart from the resource that contains
   * them - they cannot be identified independently, nor can they have their own independent
   * transaction scope. This is allowed to be a Parameters resource if and only if it is referenced
   * by a resource that provides context/meaning.
   *
   * This should never be done when the content can be identified properly, as once identification
   * is lost, it is extremely difficult (and context dependent) to restore it again. Contained
   * resources may have profiles and tags in their meta elements, but SHALL NOT have security
   * labels. Contained resources may be a resource type defined in the FHIR specification, or an
   * [additional resource](resource.html#additional).
   */
  override val contained: List<Resource> = listOf(),
  /**
   * May be used to represent additional information that is not part of the basic definition of the
   * resource. To make the use of extensions safe and managable, there is a strict set of governance
   * applied to the definition and use of extensions. Though any implementer can define an
   * extension, there is a set of requirements that SHALL be met as part of the definition of the
   * extension.
   *
   * There can be no stigma associated with the use of extensions by any application, project, or
   * standard - regardless of the institution or jurisdiction that uses or defines the extensions.
   * The use of extensions is what allows the FHIR specification to retain a core level of
   * simplicity for everyone.
   */
  override val extension: List<Extension> = listOf(),
  /**
   * May be used to represent additional information that is not part of the basic definition of the
   * resource and that modifies the understanding of the element that contains it and/or the
   * understanding of the containing element's descendants. Usually modifier elements provide
   * negation or qualification. To make the use of extensions safe and managable, there is a strict
   * set of governance applied to the definition and use of extensions. Though any implementer is
   * allowed to define an extension, there is a set of requirements that SHALL be met as part of the
   * definition of the extension. Applications processing a resource are required to check for
   * modifier extensions.
   *
   * Modifier extensions SHALL NOT change the meaning of any elements on Resource or DomainResource
   * (including cannot change the meaning of modifierExtension itself).
   *
   * There can be no stigma associated with the use of extensions by any application, project, or
   * standard - regardless of the institution or jurisdiction that uses or defines the extensions.
   * The use of extensions is what allows the FHIR specification to retain a core level of
   * simplicity for everyone.
   */
  override val modifierExtension: List<Extension> = listOf(),
  /** The status of the subscription, which marks the server state for managing the subscription. */
  public val status: Enumeration<SubscriptionStatusCodes>? = null,
  /** The type of event being conveyed with this notification. */
  public val type: Enumeration<SubscriptionNotificationType>,
  /**
   * The total number of actual events which have been generated since the Subscription was created
   * (inclusive of this notification) - regardless of how many have been successfully communicated.
   * This number is NOT incremented for handshake and heartbeat notifications.
   *
   * This element is intended to help subscribers determine if any notifications have been missed in
   * Subscriptions where delivery of notifications IS NOT guaranteed. For more information see
   * [Event Numbering](subscriptionstatus.html#event-numbering).
   */
  public val eventsSinceSubscriptionStart: Integer64? = null,
  /** Detailed information about events relevant to this subscription notification. */
  public val notificationEvent: List<NotificationEvent> = listOf(),
  /** The reference to the Subscription which generated this notification. */
  public val subscription: Reference,
  /**
   * The reference to the SubscriptionTopic for the Subscription which generated this notification.
   *
   * This value SHOULD NOT be present when using `empty` payloads, MAY be present when using
   * `id-only` payloads, and SHOULD be present when using `full-resource` payloads.
   */
  public val topic: Canonical? = null,
  /**
   * A record of errors that occurred when the server processed a notification.
   *
   * Recommended practice: clear errors when status is updated.
   */
  public val error: List<CodeableConcept> = listOf(),
) : DomainResource() {
  override fun toBuilder(): Builder {
    val builder =
      Builder(
        type,
        subscription.toBuilder(),
      )
    builder.id = id
    builder.meta = meta?.toBuilder()
    builder.implicitRules = implicitRules?.toBuilder()
    builder.language = language?.toBuilder()
    builder.text = text?.toBuilder()
    builder.contained = contained.toBuilderList()
    builder.extension = extension.toBuilderList()
    builder.modifierExtension = modifierExtension.toBuilderList()
    builder.status = status
    builder.eventsSinceSubscriptionStart = eventsSinceSubscriptionStart?.toBuilder()
    builder.notificationEvent = notificationEvent.toBuilderList()
    builder.topic = topic?.toBuilder()
    builder.error = error.toBuilderList()
    return builder
  }

  /** Detailed information about events relevant to this subscription notification. */
  @Serializable(with = SubscriptionStatusNotificationEventSerializer::class)
  public data class NotificationEvent(
    /**
     * Unique id for the element within a resource (for internal references). This may be any string
     * value that does not contain spaces.
     */
    override val id: kotlin.String? = null,
    /**
     * May be used to represent additional information that is not part of the basic definition of
     * the element. To make the use of extensions safe and managable, there is a strict set of
     * governance applied to the definition and use of extensions. Though any implementer can define
     * an extension, there is a set of requirements that SHALL be met as part of the definition of
     * the extension.
     *
     * There can be no stigma associated with the use of extensions by any application, project, or
     * standard - regardless of the institution or jurisdiction that uses or defines the extensions.
     * The use of extensions is what allows the FHIR specification to retain a core level of
     * simplicity for everyone.
     */
    override val extension: List<Extension> = listOf(),
    /**
     * May be used to represent additional information that is not part of the basic definition of
     * the element and that modifies the understanding of the element in which it is contained
     * and/or the understanding of the containing element's descendants. Usually modifier elements
     * provide negation or qualification. To make the use of extensions safe and managable, there is
     * a strict set of governance applied to the definition and use of extensions. Though any
     * implementer can define an extension, there is a set of requirements that SHALL be met as part
     * of the definition of the extension. Applications processing a resource are required to check
     * for modifier extensions.
     *
     * Modifier extensions SHALL NOT change the meaning of any elements on Resource or
     * DomainResource (including cannot change the meaning of modifierExtension itself).
     *
     * There can be no stigma associated with the use of extensions by any application, project, or
     * standard - regardless of the institution or jurisdiction that uses or defines the extensions.
     * The use of extensions is what allows the FHIR specification to retain a core level of
     * simplicity for everyone.
     */
    override val modifierExtension: List<Extension> = listOf(),
    /**
     * Either the sequential number of this event in this subscription context or a relative event
     * number for this notification.
     *
     * In subscriptions where delivery of notifications IS NOT guaranteed (e.g., REST-Hook), this
     * number is a unique and monotonically-increasing event number for a subscription. In channels
     * where delivery of notifications IS guaranteed, this number is a relative index for the events
     * present in the notification (e.g., 1, 2, etc.). For more information see
     * [Event Numbering](subscriptionstatus.html#event-numbering).
     */
    public val eventNumber: Integer64,
    /**
     * If present, one or more event codes specifying the events which triggered this notification.
     *
     * If a SubscriptionTopic includes multiple possible triggering events, this element can be used
     * to disambiguate a notification.
     */
    public val triggerEvent: List<CodeableConcept> = listOf(),
    /** The actual time this event occurred on the server. */
    public val timestamp: Instant? = null,
    /**
     * The focus of this event. While this will usually be a reference to the focus resource of the
     * event, it MAY contain a reference to a non-FHIR object.
     */
    public val focus: Reference? = null,
    /**
     * Additional context information for this event. Generally, this will contain references to
     * related resources included with the event (e.g., the Patient relevant to an Encounter),
     * however it MAY refer to non-FHIR objects.
     *
     * Note that servers have discretion on related resources to include. SubscriptionTopic
     * resources can include descriptions of likely or expected shapes in order to set implementer
     * expectations. For details see
     * [Notification Shapes](subscriptiontopic.html#notification-shape).
     */
    public val additionalContext: List<Reference> = listOf(),
    /**
     * Queries and codes that could be included with notifications of this shape. Servers MAY
     * include these queries if supported and desired in the workflow.
     */
    public val relatedQuery: List<RelatedQuery> = listOf(),
    /** Authorization context information and value (e.g., token). */
    public val authorizationHint: List<AuthorizationHint> = listOf(),
  ) : BackboneElement(), FhirBuildable {
    override fun toBuilder(): Builder {
      val builder = Builder(eventNumber.toBuilder())
      builder.id = id
      builder.extension = extension.toBuilderList()
      builder.modifierExtension = modifierExtension.toBuilderList()
      builder.triggerEvent = triggerEvent.toBuilderList()
      builder.timestamp = timestamp?.toBuilder()
      builder.focus = focus?.toBuilder()
      builder.additionalContext = additionalContext.toBuilderList()
      builder.relatedQuery = relatedQuery.toBuilderList()
      builder.authorizationHint = authorizationHint.toBuilderList()
      return builder
    }

    /**
     * Queries and codes that could be included with notifications of this shape. Servers MAY
     * include these queries if supported and desired in the workflow.
     */
    @Serializable(with = SubscriptionStatusNotificationEventRelatedQuerySerializer::class)
    public data class RelatedQuery(
      /**
       * Unique id for the element within a resource (for internal references). This may be any
       * string value that does not contain spaces.
       */
      override val id: kotlin.String? = null,
      /**
       * May be used to represent additional information that is not part of the basic definition of
       * the element. To make the use of extensions safe and managable, there is a strict set of
       * governance applied to the definition and use of extensions. Though any implementer can
       * define an extension, there is a set of requirements that SHALL be met as part of the
       * definition of the extension.
       *
       * There can be no stigma associated with the use of extensions by any application, project,
       * or standard - regardless of the institution or jurisdiction that uses or defines the
       * extensions. The use of extensions is what allows the FHIR specification to retain a core
       * level of simplicity for everyone.
       */
      override val extension: List<Extension> = listOf(),
      /**
       * May be used to represent additional information that is not part of the basic definition of
       * the element and that modifies the understanding of the element in which it is contained
       * and/or the understanding of the containing element's descendants. Usually modifier elements
       * provide negation or qualification. To make the use of extensions safe and managable, there
       * is a strict set of governance applied to the definition and use of extensions. Though any
       * implementer can define an extension, there is a set of requirements that SHALL be met as
       * part of the definition of the extension. Applications processing a resource are required to
       * check for modifier extensions.
       *
       * Modifier extensions SHALL NOT change the meaning of any elements on Resource or
       * DomainResource (including cannot change the meaning of modifierExtension itself).
       *
       * There can be no stigma associated with the use of extensions by any application, project,
       * or standard - regardless of the institution or jurisdiction that uses or defines the
       * extensions. The use of extensions is what allows the FHIR specification to retain a core
       * level of simplicity for everyone.
       */
      override val modifierExtension: List<Extension> = listOf(),
      /**
       * Coded value(s) used to describe the type of information that evaluating this query will
       * provide. Subscribers can use the values to ensure the data they request are relevant and
       * necessary for their use.
       */
      public val queryType: Coding? = null,
      /**
       * Query a subscriber can use to retrieve additional information. The exact contents of the
       * query MAY depend on the value of the `queryType`, however this SHOULD be a query suitable
       * for use as an HTTP GET request (either fully-qualified or partial).
       */
      public val query: String,
    ) : BackboneElement(), FhirBuildable {
      override fun toBuilder(): Builder {
        val builder = Builder(query.toBuilder())
        builder.id = id
        builder.extension = extension.toBuilderList()
        builder.modifierExtension = modifierExtension.toBuilderList()
        builder.queryType = queryType?.toBuilder()
        return builder
      }

      public class Builder(
        /**
         * Query a subscriber can use to retrieve additional information. The exact contents of the
         * query MAY depend on the value of the `queryType`, however this SHOULD be a query suitable
         * for use as an HTTP GET request (either fully-qualified or partial).
         */
        public var query: String.Builder
      ) : FhirBuilder {
        /**
         * Unique id for the element within a resource (for internal references). This may be any
         * string value that does not contain spaces.
         */
        public var id: kotlin.String? = null

        /**
         * May be used to represent additional information that is not part of the basic definition
         * of the element. To make the use of extensions safe and managable, there is a strict set
         * of governance applied to the definition and use of extensions. Though any implementer can
         * define an extension, there is a set of requirements that SHALL be met as part of the
         * definition of the extension.
         *
         * There can be no stigma associated with the use of extensions by any application, project,
         * or standard - regardless of the institution or jurisdiction that uses or defines the
         * extensions. The use of extensions is what allows the FHIR specification to retain a core
         * level of simplicity for everyone.
         */
        public var extension: MutableList<Extension.Builder> = mutableListOf()

        /**
         * May be used to represent additional information that is not part of the basic definition
         * of the element and that modifies the understanding of the element in which it is
         * contained and/or the understanding of the containing element's descendants. Usually
         * modifier elements provide negation or qualification. To make the use of extensions safe
         * and managable, there is a strict set of governance applied to the definition and use of
         * extensions. Though any implementer can define an extension, there is a set of
         * requirements that SHALL be met as part of the definition of the extension. Applications
         * processing a resource are required to check for modifier extensions.
         *
         * Modifier extensions SHALL NOT change the meaning of any elements on Resource or
         * DomainResource (including cannot change the meaning of modifierExtension itself).
         *
         * There can be no stigma associated with the use of extensions by any application, project,
         * or standard - regardless of the institution or jurisdiction that uses or defines the
         * extensions. The use of extensions is what allows the FHIR specification to retain a core
         * level of simplicity for everyone.
         */
        public var modifierExtension: MutableList<Extension.Builder> = mutableListOf()

        /**
         * Coded value(s) used to describe the type of information that evaluating this query will
         * provide. Subscribers can use the values to ensure the data they request are relevant and
         * necessary for their use.
         */
        public var queryType: Coding.Builder? = null

        override fun build(): RelatedQuery =
          RelatedQuery(
            id = id,
            extension = extension.buildList(),
            modifierExtension = modifierExtension.buildList(),
            queryType = queryType?.build(),
            query = query.build(),
          )
      }
    }

    /** Authorization context information and value (e.g., token). */
    @Serializable(with = SubscriptionStatusNotificationEventAuthorizationHintSerializer::class)
    public data class AuthorizationHint(
      /**
       * Unique id for the element within a resource (for internal references). This may be any
       * string value that does not contain spaces.
       */
      override val id: kotlin.String? = null,
      /**
       * May be used to represent additional information that is not part of the basic definition of
       * the element. To make the use of extensions safe and managable, there is a strict set of
       * governance applied to the definition and use of extensions. Though any implementer can
       * define an extension, there is a set of requirements that SHALL be met as part of the
       * definition of the extension.
       *
       * There can be no stigma associated with the use of extensions by any application, project,
       * or standard - regardless of the institution or jurisdiction that uses or defines the
       * extensions. The use of extensions is what allows the FHIR specification to retain a core
       * level of simplicity for everyone.
       */
      override val extension: List<Extension> = listOf(),
      /**
       * May be used to represent additional information that is not part of the basic definition of
       * the element and that modifies the understanding of the element in which it is contained
       * and/or the understanding of the containing element's descendants. Usually modifier elements
       * provide negation or qualification. To make the use of extensions safe and managable, there
       * is a strict set of governance applied to the definition and use of extensions. Though any
       * implementer can define an extension, there is a set of requirements that SHALL be met as
       * part of the definition of the extension. Applications processing a resource are required to
       * check for modifier extensions.
       *
       * Modifier extensions SHALL NOT change the meaning of any elements on Resource or
       * DomainResource (including cannot change the meaning of modifierExtension itself).
       *
       * There can be no stigma associated with the use of extensions by any application, project,
       * or standard - regardless of the institution or jurisdiction that uses or defines the
       * extensions. The use of extensions is what allows the FHIR specification to retain a core
       * level of simplicity for everyone.
       */
      override val modifierExtension: List<Extension> = listOf(),
      /**
       * Used by clients to determine what kind of authorization hint is being suggested by the
       * sender.
       */
      public val authorizationType: Coding,
      /** A value related to the authorization (e.g., a token). */
      public val `value`: String? = null,
    ) : BackboneElement(), FhirBuildable {
      override fun toBuilder(): Builder {
        val builder = Builder(authorizationType.toBuilder())
        builder.id = id
        builder.extension = extension.toBuilderList()
        builder.modifierExtension = modifierExtension.toBuilderList()
        builder.`value` = `value`?.toBuilder()
        return builder
      }

      public class Builder(
        /**
         * Used by clients to determine what kind of authorization hint is being suggested by the
         * sender.
         */
        public var authorizationType: Coding.Builder
      ) : FhirBuilder {
        /**
         * Unique id for the element within a resource (for internal references). This may be any
         * string value that does not contain spaces.
         */
        public var id: kotlin.String? = null

        /**
         * May be used to represent additional information that is not part of the basic definition
         * of the element. To make the use of extensions safe and managable, there is a strict set
         * of governance applied to the definition and use of extensions. Though any implementer can
         * define an extension, there is a set of requirements that SHALL be met as part of the
         * definition of the extension.
         *
         * There can be no stigma associated with the use of extensions by any application, project,
         * or standard - regardless of the institution or jurisdiction that uses or defines the
         * extensions. The use of extensions is what allows the FHIR specification to retain a core
         * level of simplicity for everyone.
         */
        public var extension: MutableList<Extension.Builder> = mutableListOf()

        /**
         * May be used to represent additional information that is not part of the basic definition
         * of the element and that modifies the understanding of the element in which it is
         * contained and/or the understanding of the containing element's descendants. Usually
         * modifier elements provide negation or qualification. To make the use of extensions safe
         * and managable, there is a strict set of governance applied to the definition and use of
         * extensions. Though any implementer can define an extension, there is a set of
         * requirements that SHALL be met as part of the definition of the extension. Applications
         * processing a resource are required to check for modifier extensions.
         *
         * Modifier extensions SHALL NOT change the meaning of any elements on Resource or
         * DomainResource (including cannot change the meaning of modifierExtension itself).
         *
         * There can be no stigma associated with the use of extensions by any application, project,
         * or standard - regardless of the institution or jurisdiction that uses or defines the
         * extensions. The use of extensions is what allows the FHIR specification to retain a core
         * level of simplicity for everyone.
         */
        public var modifierExtension: MutableList<Extension.Builder> = mutableListOf()

        /** A value related to the authorization (e.g., a token). */
        public var `value`: String.Builder? = null

        override fun build(): AuthorizationHint =
          AuthorizationHint(
            id = id,
            extension = extension.buildList(),
            modifierExtension = modifierExtension.buildList(),
            authorizationType = authorizationType.build(),
            `value` = `value`?.build(),
          )
      }
    }

    public class Builder(
      /**
       * Either the sequential number of this event in this subscription context or a relative event
       * number for this notification.
       *
       * In subscriptions where delivery of notifications IS NOT guaranteed (e.g., REST-Hook), this
       * number is a unique and monotonically-increasing event number for a subscription. In
       * channels where delivery of notifications IS guaranteed, this number is a relative index for
       * the events present in the notification (e.g., 1, 2, etc.). For more information see
       * [Event Numbering](subscriptionstatus.html#event-numbering).
       */
      public var eventNumber: Integer64.Builder
    ) : FhirBuilder {
      /**
       * Unique id for the element within a resource (for internal references). This may be any
       * string value that does not contain spaces.
       */
      public var id: kotlin.String? = null

      /**
       * May be used to represent additional information that is not part of the basic definition of
       * the element. To make the use of extensions safe and managable, there is a strict set of
       * governance applied to the definition and use of extensions. Though any implementer can
       * define an extension, there is a set of requirements that SHALL be met as part of the
       * definition of the extension.
       *
       * There can be no stigma associated with the use of extensions by any application, project,
       * or standard - regardless of the institution or jurisdiction that uses or defines the
       * extensions. The use of extensions is what allows the FHIR specification to retain a core
       * level of simplicity for everyone.
       */
      public var extension: MutableList<Extension.Builder> = mutableListOf()

      /**
       * May be used to represent additional information that is not part of the basic definition of
       * the element and that modifies the understanding of the element in which it is contained
       * and/or the understanding of the containing element's descendants. Usually modifier elements
       * provide negation or qualification. To make the use of extensions safe and managable, there
       * is a strict set of governance applied to the definition and use of extensions. Though any
       * implementer can define an extension, there is a set of requirements that SHALL be met as
       * part of the definition of the extension. Applications processing a resource are required to
       * check for modifier extensions.
       *
       * Modifier extensions SHALL NOT change the meaning of any elements on Resource or
       * DomainResource (including cannot change the meaning of modifierExtension itself).
       *
       * There can be no stigma associated with the use of extensions by any application, project,
       * or standard - regardless of the institution or jurisdiction that uses or defines the
       * extensions. The use of extensions is what allows the FHIR specification to retain a core
       * level of simplicity for everyone.
       */
      public var modifierExtension: MutableList<Extension.Builder> = mutableListOf()

      /**
       * If present, one or more event codes specifying the events which triggered this
       * notification.
       *
       * If a SubscriptionTopic includes multiple possible triggering events, this element can be
       * used to disambiguate a notification.
       */
      public var triggerEvent: MutableList<CodeableConcept.Builder> = mutableListOf()

      /** The actual time this event occurred on the server. */
      public var timestamp: Instant.Builder? = null

      /**
       * The focus of this event. While this will usually be a reference to the focus resource of
       * the event, it MAY contain a reference to a non-FHIR object.
       */
      public var focus: Reference.Builder? = null

      /**
       * Additional context information for this event. Generally, this will contain references to
       * related resources included with the event (e.g., the Patient relevant to an Encounter),
       * however it MAY refer to non-FHIR objects.
       *
       * Note that servers have discretion on related resources to include. SubscriptionTopic
       * resources can include descriptions of likely or expected shapes in order to set implementer
       * expectations. For details see
       * [Notification Shapes](subscriptiontopic.html#notification-shape).
       */
      public var additionalContext: MutableList<Reference.Builder> = mutableListOf()

      /**
       * Queries and codes that could be included with notifications of this shape. Servers MAY
       * include these queries if supported and desired in the workflow.
       */
      public var relatedQuery: MutableList<RelatedQuery.Builder> = mutableListOf()

      /** Authorization context information and value (e.g., token). */
      public var authorizationHint: MutableList<AuthorizationHint.Builder> = mutableListOf()

      override fun build(): NotificationEvent =
        NotificationEvent(
          id = id,
          extension = extension.buildList(),
          modifierExtension = modifierExtension.buildList(),
          eventNumber = eventNumber.build(),
          triggerEvent = triggerEvent.buildList(),
          timestamp = timestamp?.build(),
          focus = focus?.build(),
          additionalContext = additionalContext.buildList(),
          relatedQuery = relatedQuery.buildList(),
          authorizationHint = authorizationHint.buildList(),
        )
    }
  }

  public class Builder(
    /** The type of event being conveyed with this notification. */
    public var type: Enumeration<SubscriptionNotificationType>,
    /** The reference to the Subscription which generated this notification. */
    public var subscription: Reference.Builder,
  ) : DomainResource.Builder() {
    /**
     * The logical id of the resource, as used in the URL for the resource. Once assigned, this
     * value never changes.
     *
     * Within the context of the FHIR RESTful interactions, the resource has an id except for cases
     * like the create and conditional update. Otherwise, the use of the resource id depends on the
     * given use case.
     */
    override var id: kotlin.String? = null

    /**
     * The metadata about the resource. This is content that is maintained by the infrastructure.
     * Changes to the content might not always be associated with version changes to the resource.
     */
    public var meta: Meta.Builder? = null

    /**
     * A reference to a set of rules that were followed when the resource was constructed, and which
     * must be understood when processing the content. Often, this is a reference to an
     * implementation guide that defines the special rules along with other profiles etc. For
     * DomainResources, if more than one implicitRules policy applies, additional policies may be
     * conveyed using the
     * [additionalImplicitRules](https://build.fhir.org/ig/HL7/fhir-extensions/StructureDefinition-additionalImplicitRules.html)
     * extension.
     *
     * Asserting this rule set restricts the content to be only understood by a limited set of
     * trading partners. This inherently limits the usefulness of the data in the long term.
     * However, the existing health eco-system is highly fractured, and not yet ready to define,
     * collect, and exchange data in a generally computable sense. Wherever possible, implementers
     * and/or specification writers should avoid using this element. Often, when used, the URL is a
     * reference to an implementation guide that defines these special rules as part of its
     * narrative along with other profiles, value sets, etc.
     */
    public var implicitRules: Uri.Builder? = null

    /**
     * The base language in which the resource is written.
     *
     * Language is provided to support indexing and accessibility (typically, services such as text
     * to speech use the language tag). The html language tag in the narrative applies to the
     * narrative. The language tag on the resource may be used to specify the language of other
     * presentations generated from the data in the resource. Not all the content has to be in the
     * base language. The Resource.language should not be assumed to apply to the narrative
     * automatically. If a language is specified, it should it also be specified on the div element
     * in the html (see rules in HTML5 for information about the relationship between xml:lang and
     * the html lang attribute).
     */
    public var language: Code.Builder? = null

    /**
     * A human-readable narrative that contains a summary of the resource and can be used to
     * represent the content of the resource to a human. The narrative need not encode all the
     * structured data, but is required to contain sufficient detail to make it "clinically safe"
     * for a human to just read the narrative. Resource definitions may define what content should
     * be represented in the narrative to ensure clinical safety.
     *
     * Contained resources do not have a narrative. Resources that are not contained SHOULD have a
     * narrative. In some cases, a resource may only have text with little or no additional discrete
     * data (as long as all minOccurs=1 elements are satisfied). This may be necessary for data from
     * legacy systems where information is captured as a "text blob" or where text is additionally
     * entered raw or narrated and encoded information is added later.
     */
    public var text: Narrative.Builder? = null

    /**
     * These resources do not have an independent existence apart from the resource that contains
     * them - they cannot be identified independently, nor can they have their own independent
     * transaction scope. This is allowed to be a Parameters resource if and only if it is
     * referenced by a resource that provides context/meaning.
     *
     * This should never be done when the content can be identified properly, as once identification
     * is lost, it is extremely difficult (and context dependent) to restore it again. Contained
     * resources may have profiles and tags in their meta elements, but SHALL NOT have security
     * labels. Contained resources may be a resource type defined in the FHIR specification, or an
     * [additional resource](resource.html#additional).
     */
    public var contained: MutableList<Resource.Builder> = mutableListOf()

    /**
     * May be used to represent additional information that is not part of the basic definition of
     * the resource. To make the use of extensions safe and managable, there is a strict set of
     * governance applied to the definition and use of extensions. Though any implementer can define
     * an extension, there is a set of requirements that SHALL be met as part of the definition of
     * the extension.
     *
     * There can be no stigma associated with the use of extensions by any application, project, or
     * standard - regardless of the institution or jurisdiction that uses or defines the extensions.
     * The use of extensions is what allows the FHIR specification to retain a core level of
     * simplicity for everyone.
     */
    public var extension: MutableList<Extension.Builder> = mutableListOf()

    /**
     * May be used to represent additional information that is not part of the basic definition of
     * the resource and that modifies the understanding of the element that contains it and/or the
     * understanding of the containing element's descendants. Usually modifier elements provide
     * negation or qualification. To make the use of extensions safe and managable, there is a
     * strict set of governance applied to the definition and use of extensions. Though any
     * implementer is allowed to define an extension, there is a set of requirements that SHALL be
     * met as part of the definition of the extension. Applications processing a resource are
     * required to check for modifier extensions.
     *
     * Modifier extensions SHALL NOT change the meaning of any elements on Resource or
     * DomainResource (including cannot change the meaning of modifierExtension itself).
     *
     * There can be no stigma associated with the use of extensions by any application, project, or
     * standard - regardless of the institution or jurisdiction that uses or defines the extensions.
     * The use of extensions is what allows the FHIR specification to retain a core level of
     * simplicity for everyone.
     */
    public var modifierExtension: MutableList<Extension.Builder> = mutableListOf()

    /**
     * The status of the subscription, which marks the server state for managing the subscription.
     */
    public var status: Enumeration<SubscriptionStatusCodes>? = null

    /**
     * The total number of actual events which have been generated since the Subscription was
     * created (inclusive of this notification) - regardless of how many have been successfully
     * communicated. This number is NOT incremented for handshake and heartbeat notifications.
     *
     * This element is intended to help subscribers determine if any notifications have been missed
     * in Subscriptions where delivery of notifications IS NOT guaranteed. For more information see
     * [Event Numbering](subscriptionstatus.html#event-numbering).
     */
    public var eventsSinceSubscriptionStart: Integer64.Builder? = null

    /** Detailed information about events relevant to this subscription notification. */
    public var notificationEvent: MutableList<NotificationEvent.Builder> = mutableListOf()

    /**
     * The reference to the SubscriptionTopic for the Subscription which generated this
     * notification.
     *
     * This value SHOULD NOT be present when using `empty` payloads, MAY be present when using
     * `id-only` payloads, and SHOULD be present when using `full-resource` payloads.
     */
    public var topic: Canonical.Builder? = null

    /**
     * A record of errors that occurred when the server processed a notification.
     *
     * Recommended practice: clear errors when status is updated.
     */
    public var error: MutableList<CodeableConcept.Builder> = mutableListOf()

    override fun build(): SubscriptionStatus =
      SubscriptionStatus(
        id = id,
        meta = meta?.build(),
        implicitRules = implicitRules?.build(),
        language = language?.build(),
        text = text?.build(),
        contained = contained.buildList(),
        extension = extension.buildList(),
        modifierExtension = modifierExtension.buildList(),
        status = status,
        type = type,
        eventsSinceSubscriptionStart = eventsSinceSubscriptionStart?.build(),
        notificationEvent = notificationEvent.buildList(),
        subscription = subscription.build(),
        topic = topic?.build(),
        error = error.buildList(),
      )
  }
}
