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

import dev.ohs.fhir.model.serializers.VirtualServiceDetailSerializer
import kotlin.Suppress
import kotlin.collections.List
import kotlin.collections.MutableList
import kotlinx.serialization.Serializable

/**
 * VirtualServiceDetail Type: The set of values required to describe a virtual service's connection
 * details, including some limitations of the service.
 */
@Serializable(with = VirtualServiceDetailSerializer::class)
public data class VirtualServiceDetail(
  /**
   * Unique id for the element within a resource (for internal references). This may be any string
   * value that does not contain spaces.
   */
  override val id: kotlin.String? = null,
  /**
   * May be used to represent additional information that is not part of the basic definition of the
   * element. To make the use of extensions safe and managable, there is a strict set of governance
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
   * The type of virtual service to connect to (i.e. Teams, Zoom, Specific VMR technology,
   * WhatsApp).
   *
   * As this type defines what the virtual service is, it then defines what address and additional
   * information might be relevant.
   *
   * Some profiles could be used for specific types to define what the other values could/should be.
   */
  public val channelType: Coding? = null,
  /**
   * What address or number needs to be used for a user to connect to the virtual service to join.
   * The channelType informs as to which datatype is appropriate to use (requires knowledge of the
   * specific type).
   */
  public val address: Address? = null,
  /**
   * A web address that provides additional details on the call, such as alternative/regional call
   * in numbers, or other associated services.
   */
  public val additionalInfo: List<Url> = listOf(),
  /**
   * Maximum number of participants supported by the virtual service where there are limitations
   * imposed.
   *
   * Some services have only a limitted number of participants permitted to connect at a time, this
   * is typically used in "shared" virtual services that you might find on location resources.
   *
   * Typically on-demand services might not have these restrictions.
   */
  public val maxParticipants: PositiveInt? = null,
  /**
   * Some systems require an additional factor/value be provided to access the service.
   *
   * Some services require a session key to be able to access the service once connected.
   *
   * This could be in cases where a shared number is used, and a session key is added to put into a
   * private line, or to identify the participant in a call.
   */
  public val sessionKey: String? = null,
) : DataType(), FhirBuildable {
  override fun toBuilder(): Builder {
    val builder = Builder()
    builder.id = id
    builder.extension = extension.toBuilderList()
    builder.channelType = channelType?.toBuilder()
    builder.address = address
    builder.additionalInfo = additionalInfo.toBuilderList()
    builder.maxParticipants = maxParticipants?.toBuilder()
    builder.sessionKey = sessionKey?.toBuilder()
    return builder
  }

  public sealed interface Address : FhirChoice {
    public fun asUrl(): Url? = this as? Url

    public fun asString(): String? = this as? String

    public fun asContactPoint(): ContactPoint? = this as? ContactPoint

    public fun asExtendedContactDetail(): ExtendedContactDetail? = this as? ExtendedContactDetail

    public data class Url(override val `value`: dev.ohs.fhir.model.Url) : Address

    public data class String(override val `value`: dev.ohs.fhir.model.String) : Address

    public data class ContactPoint(override val `value`: dev.ohs.fhir.model.ContactPoint) : Address

    public data class ExtendedContactDetail(
      override val `value`: dev.ohs.fhir.model.ExtendedContactDetail
    ) : Address

    public companion object {
      internal fun from(
        urlValue: dev.ohs.fhir.model.Url?,
        stringValue: dev.ohs.fhir.model.String?,
        contactPointValue: dev.ohs.fhir.model.ContactPoint?,
        extendedContactDetailValue: dev.ohs.fhir.model.ExtendedContactDetail?,
      ): Address? {
        if (urlValue != null) return Url(urlValue)
        if (stringValue != null) return String(stringValue)
        if (contactPointValue != null) return ContactPoint(contactPointValue)
        if (extendedContactDetailValue != null)
          return ExtendedContactDetail(extendedContactDetailValue)
        return null
      }
    }
  }

  public open class Builder() : FhirBuilder {
    /**
     * Unique id for the element within a resource (for internal references). This may be any string
     * value that does not contain spaces.
     */
    public open var id: kotlin.String? = null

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
    public open var extension: MutableList<Extension.Builder> = mutableListOf()

    /**
     * The type of virtual service to connect to (i.e. Teams, Zoom, Specific VMR technology,
     * WhatsApp).
     *
     * As this type defines what the virtual service is, it then defines what address and additional
     * information might be relevant.
     *
     * Some profiles could be used for specific types to define what the other values could/should
     * be.
     */
    public open var channelType: Coding.Builder? = null

    /**
     * What address or number needs to be used for a user to connect to the virtual service to join.
     * The channelType informs as to which datatype is appropriate to use (requires knowledge of the
     * specific type).
     */
    public open var address: Address? = null

    /**
     * A web address that provides additional details on the call, such as alternative/regional call
     * in numbers, or other associated services.
     */
    public open var additionalInfo: MutableList<Url.Builder> = mutableListOf()

    /**
     * Maximum number of participants supported by the virtual service where there are limitations
     * imposed.
     *
     * Some services have only a limitted number of participants permitted to connect at a time,
     * this is typically used in "shared" virtual services that you might find on location
     * resources.
     *
     * Typically on-demand services might not have these restrictions.
     */
    public open var maxParticipants: PositiveInt.Builder? = null

    /**
     * Some systems require an additional factor/value be provided to access the service.
     *
     * Some services require a session key to be able to access the service once connected.
     *
     * This could be in cases where a shared number is used, and a session key is added to put into
     * a private line, or to identify the participant in a call.
     */
    public open var sessionKey: String.Builder? = null

    open override fun build(): VirtualServiceDetail =
      VirtualServiceDetail(
        id = id,
        extension = extension.buildList(),
        channelType = channelType?.build(),
        address = address,
        additionalInfo = additionalInfo.buildList(),
        maxParticipants = maxParticipants?.build(),
        sessionKey = sessionKey?.build(),
      )
  }
}
