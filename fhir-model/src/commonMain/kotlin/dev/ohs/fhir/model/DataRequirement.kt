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

import dev.ohs.fhir.model.serializers.DataRequirementCodeFilterSerializer
import dev.ohs.fhir.model.serializers.DataRequirementDateFilterSerializer
import dev.ohs.fhir.model.serializers.DataRequirementSerializer
import dev.ohs.fhir.model.serializers.DataRequirementSortSerializer
import dev.ohs.fhir.model.serializers.DataRequirementValueFilterSerializer
import dev.ohs.fhir.model.terminologies.FHIRTypes
import dev.ohs.fhir.model.terminologies.SortDirection
import kotlin.Suppress
import kotlin.collections.List
import kotlin.collections.MutableList
import kotlinx.serialization.Serializable

/**
 * DataRequirement Type: Describes a required data item for evaluation in terms of the type of data,
 * and optional code or date-based filters of the data.
 */
@Serializable(with = DataRequirementSerializer::class)
public data class DataRequirement(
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
   * The type of the required data, specified as the type name of a resource. For profiles, this
   * value is set to the type of the base resource of the profile.
   */
  public val type: Enumeration<FHIRTypes>,
  /** The profile of the required data, specified as the uri of the profile definition. */
  public val profile: List<Canonical> = listOf(),
  /**
   * The intended subjects of the data requirement. If this element is not provided, a Patient
   * subject is assumed.
   *
   * The subject of a data requirement is critical, as the data being specified is determined with
   * respect to a particular subject. This corresponds roughly to the notion of a Compartment in
   * that it limits what data is available based on its relationship to the subject. In CQL, this
   * corresponds to the context declaration.
   */
  public val subject: Subject? = null,
  /**
   * Indicates that specific elements of the type are referenced by the knowledge module and must be
   * supported by the consumer in order to obtain an effective evaluation. This does not mean that a
   * value is required for this element, only that the consuming system must understand the element
   * and be able to provide values for it if they are available.
   *
   * The value of mustSupport SHALL be a FHIRPath resolvable on the type of the DataRequirement. The
   * path SHALL consist only of identifiers, constant indexers, and .resolve() (see the
   * [Simple FHIRPath Profile](fhirpath.html#simple) for full details).
   */
  public val mustSupport: List<String> = listOf(),
  /**
   * Code filters specify additional constraints on the data, specifying the value set of interest
   * for a particular element of the data. Each code filter defines an additional constraint on the
   * data, i.e. code filters are AND'ed, not OR'ed.
   */
  public val codeFilter: List<CodeFilter> = listOf(),
  /**
   * Date filters specify additional constraints on the data in terms of the applicable date range
   * for specific elements. Each date filter specifies an additional constraint on the data, i.e.
   * date filters are AND'ed, not OR'ed.
   */
  public val dateFilter: List<DateFilter> = listOf(),
  /**
   * Value filters specify additional constraints on the data for elements other than code-valued or
   * date-valued. Each value filter specifies an additional constraint on the data (i.e.
   * valueFilters are AND'ed, not OR'ed).
   */
  public val valueFilter: List<ValueFilter> = listOf(),
  /**
   * Specifies a maximum number of results that are required (uses the _count search parameter).
   *
   * This element can be used in combination with the sort element to specify quota requirements
   * such as "the most recent 5" or "the highest 5".
   */
  public val limit: PositiveInt? = null,
  /**
   * Specifies the order of the results to be returned.
   *
   * This element can be used in combination with the sort element to specify quota requirements
   * such as "the most recent 5" or "the highest 5". When multiple sorts are specified, they are
   * applied in the order they appear in the resource.
   */
  public val sort: List<Sort> = listOf(),
) : DataType(), FhirBuildable {
  override fun toBuilder(): Builder {
    val builder = Builder(type)
    builder.id = id
    builder.extension = extension.toBuilderList()
    builder.profile = profile.toBuilderList()
    builder.subject = subject
    builder.mustSupport = mustSupport.toBuilderList()
    builder.codeFilter = codeFilter.toBuilderList()
    builder.dateFilter = dateFilter.toBuilderList()
    builder.valueFilter = valueFilter.toBuilderList()
    builder.limit = limit?.toBuilder()
    builder.sort = sort.toBuilderList()
    return builder
  }

  /**
   * Code filters specify additional constraints on the data, specifying the value set of interest
   * for a particular element of the data. Each code filter defines an additional constraint on the
   * data, i.e. code filters are AND'ed, not OR'ed.
   */
  @Serializable(with = DataRequirementCodeFilterSerializer::class)
  public data class CodeFilter(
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
     * The code-valued attribute of the filter. The specified path SHALL be a FHIRPath resolvable on
     * the specified type of the DataRequirement, and SHALL consist only of identifiers, constant
     * indexers, and .resolve(). The path is allowed to contain qualifiers (.) to traverse
     * sub-elements, as well as indexers ([x]) to traverse multiple-cardinality sub-elements (see
     * the [Simple FHIRPath Profile](fhirpath.html#simple) for full details). Note that the index
     * must be an integer constant. The path must resolve to an element of type code, Coding, or
     * CodeableConcept.
     *
     * The path attribute contains a [Simple FHIRPath Subset](fhirpath.html#simple) that allows path
     * traversal, but not calculation.
     */
    public val path: String? = null,
    /**
     * A token parameter that refers to a search parameter defined on the specified type of the
     * DataRequirement, and which searches on elements of type code, Coding, or CodeableConcept.
     */
    public val searchParam: String? = null,
    /**
     * The valueset for the code filter. The valueSet and code elements are additive. If valueSet is
     * specified, the filter will return only those data items for which the value of the
     * code-valued element specified in the path is a member of the specified valueset.
     */
    public val valueSet: Canonical? = null,
    /**
     * The codes for the code filter. If values are given, the filter will return only those data
     * items for which the code-valued attribute specified by the path has a value that is one of
     * the specified codes. If codes are specified in addition to a value set, the filter returns
     * items matching a code in the value set or one of the specified codes.
     */
    public val code: List<Coding> = listOf(),
  ) : Element(), FhirBuildable {
    override fun toBuilder(): Builder {
      val builder = Builder()
      builder.id = id
      builder.extension = extension.toBuilderList()
      builder.path = path?.toBuilder()
      builder.searchParam = searchParam?.toBuilder()
      builder.valueSet = valueSet?.toBuilder()
      builder.code = code.toBuilderList()
      return builder
    }

    public class Builder() : FhirBuilder {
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
       * The code-valued attribute of the filter. The specified path SHALL be a FHIRPath resolvable
       * on the specified type of the DataRequirement, and SHALL consist only of identifiers,
       * constant indexers, and .resolve(). The path is allowed to contain qualifiers (.) to
       * traverse sub-elements, as well as indexers ([x]) to traverse multiple-cardinality
       * sub-elements (see the [Simple FHIRPath Profile](fhirpath.html#simple) for full details).
       * Note that the index must be an integer constant. The path must resolve to an element of
       * type code, Coding, or CodeableConcept.
       *
       * The path attribute contains a [Simple FHIRPath Subset](fhirpath.html#simple) that allows
       * path traversal, but not calculation.
       */
      public var path: String.Builder? = null

      /**
       * A token parameter that refers to a search parameter defined on the specified type of the
       * DataRequirement, and which searches on elements of type code, Coding, or CodeableConcept.
       */
      public var searchParam: String.Builder? = null

      /**
       * The valueset for the code filter. The valueSet and code elements are additive. If valueSet
       * is specified, the filter will return only those data items for which the value of the
       * code-valued element specified in the path is a member of the specified valueset.
       */
      public var valueSet: Canonical.Builder? = null

      /**
       * The codes for the code filter. If values are given, the filter will return only those data
       * items for which the code-valued attribute specified by the path has a value that is one of
       * the specified codes. If codes are specified in addition to a value set, the filter returns
       * items matching a code in the value set or one of the specified codes.
       */
      public var code: MutableList<Coding.Builder> = mutableListOf()

      override fun build(): CodeFilter =
        CodeFilter(
          id = id,
          extension = extension.buildList(),
          path = path?.build(),
          searchParam = searchParam?.build(),
          valueSet = valueSet?.build(),
          code = code.buildList(),
        )
    }
  }

  /**
   * Date filters specify additional constraints on the data in terms of the applicable date range
   * for specific elements. Each date filter specifies an additional constraint on the data, i.e.
   * date filters are AND'ed, not OR'ed.
   */
  @Serializable(with = DataRequirementDateFilterSerializer::class)
  public data class DateFilter(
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
     * The date-valued attribute of the filter. The specified path SHALL be a FHIRPath resolvable on
     * the specified type of the DataRequirement, and SHALL consist only of identifiers, constant
     * indexers, and .resolve(). The path is allowed to contain qualifiers (.) to traverse
     * sub-elements, as well as indexers ([x]) to traverse multiple-cardinality sub-elements (see
     * the [Simple FHIRPath Profile](fhirpath.html#simple) for full details). Note that the index
     * must be an integer constant. The path must resolve to an element of type date, dateTime,
     * Period, Schedule, or Timing.
     *
     * The path attribute contains a [Simple FHIR Subset](fhirpath.html#simple) that allows path
     * traversal, but not calculation.
     */
    public val path: String? = null,
    /**
     * A date parameter that refers to a search parameter defined on the specified type of the
     * DataRequirement, and which searches on elements of type date, dateTime, Period, Schedule, or
     * Timing.
     */
    public val searchParam: String? = null,
    /**
     * The value of the filter. If period is specified, the filter will return only those data items
     * that fall within the bounds determined by the Period, inclusive of the period boundaries. If
     * dateTime is specified, the filter will return only those data items that are equal to the
     * specified dateTime. If a Duration is specified, the filter will return only those data items
     * that fall within Duration before now.
     */
    public val `value`: Value? = null,
  ) : Element(), FhirBuildable {
    override fun toBuilder(): Builder {
      val builder = Builder()
      builder.id = id
      builder.extension = extension.toBuilderList()
      builder.path = path?.toBuilder()
      builder.searchParam = searchParam?.toBuilder()
      builder.`value` = `value`
      return builder
    }

    public sealed interface Value : FhirChoice {
      public fun asDateTime(): DateTime? = this as? DateTime

      public fun asPeriod(): Period? = this as? Period

      public fun asDuration(): Duration? = this as? Duration

      public data class DateTime(override val `value`: dev.ohs.fhir.model.DateTime) : Value

      public data class Period(override val `value`: dev.ohs.fhir.model.Period) : Value

      public data class Duration(override val `value`: dev.ohs.fhir.model.Duration) : Value

      public companion object {
        internal fun from(
          dateTimeValue: dev.ohs.fhir.model.DateTime?,
          periodValue: dev.ohs.fhir.model.Period?,
          durationValue: dev.ohs.fhir.model.Duration?,
        ): Value? {
          if (dateTimeValue != null) return DateTime(dateTimeValue)
          if (periodValue != null) return Period(periodValue)
          if (durationValue != null) return Duration(durationValue)
          return null
        }
      }
    }

    public class Builder() : FhirBuilder {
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
       * The date-valued attribute of the filter. The specified path SHALL be a FHIRPath resolvable
       * on the specified type of the DataRequirement, and SHALL consist only of identifiers,
       * constant indexers, and .resolve(). The path is allowed to contain qualifiers (.) to
       * traverse sub-elements, as well as indexers ([x]) to traverse multiple-cardinality
       * sub-elements (see the [Simple FHIRPath Profile](fhirpath.html#simple) for full details).
       * Note that the index must be an integer constant. The path must resolve to an element of
       * type date, dateTime, Period, Schedule, or Timing.
       *
       * The path attribute contains a [Simple FHIR Subset](fhirpath.html#simple) that allows path
       * traversal, but not calculation.
       */
      public var path: String.Builder? = null

      /**
       * A date parameter that refers to a search parameter defined on the specified type of the
       * DataRequirement, and which searches on elements of type date, dateTime, Period, Schedule,
       * or Timing.
       */
      public var searchParam: String.Builder? = null

      /**
       * The value of the filter. If period is specified, the filter will return only those data
       * items that fall within the bounds determined by the Period, inclusive of the period
       * boundaries. If dateTime is specified, the filter will return only those data items that are
       * equal to the specified dateTime. If a Duration is specified, the filter will return only
       * those data items that fall within Duration before now.
       */
      public var `value`: Value? = null

      override fun build(): DateFilter =
        DateFilter(
          id = id,
          extension = extension.buildList(),
          path = path?.build(),
          searchParam = searchParam?.build(),
          `value` = `value`,
        )
    }
  }

  /**
   * Value filters specify additional constraints on the data for elements other than code-valued or
   * date-valued. Each value filter specifies an additional constraint on the data (i.e.
   * valueFilters are AND'ed, not OR'ed).
   */
  @Serializable(with = DataRequirementValueFilterSerializer::class)
  public data class ValueFilter(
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
     * The attribute of the filter. The specified path SHALL be a FHIRPath resolvable on the
     * specified type of the DataRequirement, and SHALL consist only of identifiers, constant
     * indexers, and .resolve(). The path is allowed to contain qualifiers (.) to traverse
     * sub-elements, as well as indexers ([x]) to traverse multiple-cardinality sub-elements (see
     * the [Simple FHIRPath Profile](fhirpath.html#simple) for full details). Note that the index
     * must be an integer constant. The path must resolve to an element of a type that is comparable
     * to the valueFilter.value[x] element for the filter.
     *
     * The path attribute contains a [Simple FHIR Subset](fhirpath.html#simple) that allows path
     * traversal, but not calculation.
     */
    public val path: String? = null,
    /**
     * A search parameter defined on the specified type of the DataRequirement, and which searches
     * on elements of a type compatible with the type of the valueFilter.value[x] for the filter.
     */
    public val searchParam: String? = null,
    /** The comparator to be used to determine whether the value is matching. */
    public val comparator: Code? = null,
    /**
     * The value of the filter. The filter will return only those data items that satisfy the
     * specified comparator relative to this value.
     */
    public val `value`: Value? = null,
  ) : Element(), FhirBuildable {
    override fun toBuilder(): Builder {
      val builder = Builder()
      builder.id = id
      builder.extension = extension.toBuilderList()
      builder.path = path?.toBuilder()
      builder.searchParam = searchParam?.toBuilder()
      builder.comparator = comparator?.toBuilder()
      builder.`value` = `value`
      return builder
    }

    public sealed interface Value : FhirChoice {
      public fun asBoolean(): Boolean? = this as? Boolean

      public fun asInteger(): Integer? = this as? Integer

      public fun asString(): String? = this as? String

      public fun asQuantity(): Quantity? = this as? Quantity

      public fun asRange(): Range? = this as? Range

      public fun asRatio(): Ratio? = this as? Ratio

      public fun asRatioRange(): RatioRange? = this as? RatioRange

      public data class Boolean(override val `value`: dev.ohs.fhir.model.Boolean) : Value

      public data class Integer(override val `value`: dev.ohs.fhir.model.Integer) : Value

      public data class String(override val `value`: dev.ohs.fhir.model.String) : Value

      public data class Quantity(override val `value`: dev.ohs.fhir.model.Quantity) : Value

      public data class Range(override val `value`: dev.ohs.fhir.model.Range) : Value

      public data class Ratio(override val `value`: dev.ohs.fhir.model.Ratio) : Value

      public data class RatioRange(override val `value`: dev.ohs.fhir.model.RatioRange) : Value

      public companion object {
        internal fun from(
          booleanValue: dev.ohs.fhir.model.Boolean?,
          integerValue: dev.ohs.fhir.model.Integer?,
          stringValue: dev.ohs.fhir.model.String?,
          quantityValue: dev.ohs.fhir.model.Quantity?,
          rangeValue: dev.ohs.fhir.model.Range?,
          ratioValue: dev.ohs.fhir.model.Ratio?,
          ratioRangeValue: dev.ohs.fhir.model.RatioRange?,
        ): Value? {
          if (booleanValue != null) return Boolean(booleanValue)
          if (integerValue != null) return Integer(integerValue)
          if (stringValue != null) return String(stringValue)
          if (quantityValue != null) return Quantity(quantityValue)
          if (rangeValue != null) return Range(rangeValue)
          if (ratioValue != null) return Ratio(ratioValue)
          if (ratioRangeValue != null) return RatioRange(ratioRangeValue)
          return null
        }
      }
    }

    public class Builder() : FhirBuilder {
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
       * The attribute of the filter. The specified path SHALL be a FHIRPath resolvable on the
       * specified type of the DataRequirement, and SHALL consist only of identifiers, constant
       * indexers, and .resolve(). The path is allowed to contain qualifiers (.) to traverse
       * sub-elements, as well as indexers ([x]) to traverse multiple-cardinality sub-elements (see
       * the [Simple FHIRPath Profile](fhirpath.html#simple) for full details). Note that the index
       * must be an integer constant. The path must resolve to an element of a type that is
       * comparable to the valueFilter.value[x] element for the filter.
       *
       * The path attribute contains a [Simple FHIR Subset](fhirpath.html#simple) that allows path
       * traversal, but not calculation.
       */
      public var path: String.Builder? = null

      /**
       * A search parameter defined on the specified type of the DataRequirement, and which searches
       * on elements of a type compatible with the type of the valueFilter.value[x] for the filter.
       */
      public var searchParam: String.Builder? = null

      /** The comparator to be used to determine whether the value is matching. */
      public var comparator: Code.Builder? = null

      /**
       * The value of the filter. The filter will return only those data items that satisfy the
       * specified comparator relative to this value.
       */
      public var `value`: Value? = null

      override fun build(): ValueFilter =
        ValueFilter(
          id = id,
          extension = extension.buildList(),
          path = path?.build(),
          searchParam = searchParam?.build(),
          comparator = comparator?.build(),
          `value` = `value`,
        )
    }
  }

  /** Specifies the order of the results to be returned. */
  @Serializable(with = DataRequirementSortSerializer::class)
  public data class Sort(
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
     * The attribute of the sort. The specified path must be resolvable from the type of the
     * required data. The path is allowed to contain qualifiers (.) to traverse sub-elements, as
     * well as indexers ([x]) to traverse multiple-cardinality sub-elements. Note that the index
     * must be an integer constant.
     */
    public val path: String,
    /** The direction of the sort, ascending or descending. */
    public val direction: Enumeration<SortDirection>,
  ) : Element(), FhirBuildable {
    override fun toBuilder(): Builder {
      val builder =
        Builder(
          path.toBuilder(),
          direction,
        )
      builder.id = id
      builder.extension = extension.toBuilderList()
      return builder
    }

    public class Builder(
      /**
       * The attribute of the sort. The specified path must be resolvable from the type of the
       * required data. The path is allowed to contain qualifiers (.) to traverse sub-elements, as
       * well as indexers ([x]) to traverse multiple-cardinality sub-elements. Note that the index
       * must be an integer constant.
       */
      public var path: String.Builder,
      /** The direction of the sort, ascending or descending. */
      public var direction: Enumeration<SortDirection>,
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

      override fun build(): Sort =
        Sort(
          id = id,
          extension = extension.buildList(),
          path = path.build(),
          direction = direction,
        )
    }
  }

  public sealed interface Subject : FhirChoice {
    public fun asCodeableConcept(): CodeableConcept? = this as? CodeableConcept

    public fun asReference(): Reference? = this as? Reference

    public data class CodeableConcept(override val `value`: dev.ohs.fhir.model.CodeableConcept) :
      Subject

    public data class Reference(override val `value`: dev.ohs.fhir.model.Reference) : Subject

    public companion object {
      internal fun from(
        codeableConceptValue: dev.ohs.fhir.model.CodeableConcept?,
        referenceValue: dev.ohs.fhir.model.Reference?,
      ): Subject? {
        if (codeableConceptValue != null) return CodeableConcept(codeableConceptValue)
        if (referenceValue != null) return Reference(referenceValue)
        return null
      }
    }
  }

  public open class Builder(
    /**
     * The type of the required data, specified as the type name of a resource. For profiles, this
     * value is set to the type of the base resource of the profile.
     */
    public open var type: Enumeration<FHIRTypes>
  ) : FhirBuilder {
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

    /** The profile of the required data, specified as the uri of the profile definition. */
    public open var profile: MutableList<Canonical.Builder> = mutableListOf()

    /**
     * The intended subjects of the data requirement. If this element is not provided, a Patient
     * subject is assumed.
     *
     * The subject of a data requirement is critical, as the data being specified is determined with
     * respect to a particular subject. This corresponds roughly to the notion of a Compartment in
     * that it limits what data is available based on its relationship to the subject. In CQL, this
     * corresponds to the context declaration.
     */
    public open var subject: Subject? = null

    /**
     * Indicates that specific elements of the type are referenced by the knowledge module and must
     * be supported by the consumer in order to obtain an effective evaluation. This does not mean
     * that a value is required for this element, only that the consuming system must understand the
     * element and be able to provide values for it if they are available.
     *
     * The value of mustSupport SHALL be a FHIRPath resolvable on the type of the DataRequirement.
     * The path SHALL consist only of identifiers, constant indexers, and .resolve() (see the
     * [Simple FHIRPath Profile](fhirpath.html#simple) for full details).
     */
    public open var mustSupport: MutableList<String.Builder> = mutableListOf()

    /**
     * Code filters specify additional constraints on the data, specifying the value set of interest
     * for a particular element of the data. Each code filter defines an additional constraint on
     * the data, i.e. code filters are AND'ed, not OR'ed.
     */
    public open var codeFilter: MutableList<CodeFilter.Builder> = mutableListOf()

    /**
     * Date filters specify additional constraints on the data in terms of the applicable date range
     * for specific elements. Each date filter specifies an additional constraint on the data, i.e.
     * date filters are AND'ed, not OR'ed.
     */
    public open var dateFilter: MutableList<DateFilter.Builder> = mutableListOf()

    /**
     * Value filters specify additional constraints on the data for elements other than code-valued
     * or date-valued. Each value filter specifies an additional constraint on the data (i.e.
     * valueFilters are AND'ed, not OR'ed).
     */
    public open var valueFilter: MutableList<ValueFilter.Builder> = mutableListOf()

    /**
     * Specifies a maximum number of results that are required (uses the _count search parameter).
     *
     * This element can be used in combination with the sort element to specify quota requirements
     * such as "the most recent 5" or "the highest 5".
     */
    public open var limit: PositiveInt.Builder? = null

    /**
     * Specifies the order of the results to be returned.
     *
     * This element can be used in combination with the sort element to specify quota requirements
     * such as "the most recent 5" or "the highest 5". When multiple sorts are specified, they are
     * applied in the order they appear in the resource.
     */
    public open var sort: MutableList<Sort.Builder> = mutableListOf()

    open override fun build(): DataRequirement =
      DataRequirement(
        id = id,
        extension = extension.buildList(),
        type = type,
        profile = profile.buildList(),
        subject = subject,
        mustSupport = mustSupport.buildList(),
        codeFilter = codeFilter.buildList(),
        dateFilter = dateFilter.buildList(),
        valueFilter = valueFilter.buildList(),
        limit = limit?.build(),
        sort = sort.buildList(),
      )
  }
}
