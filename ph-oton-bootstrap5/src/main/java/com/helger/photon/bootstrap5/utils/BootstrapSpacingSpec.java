/*
 * Copyright (C) 2025-2026 Philip Helger (www.helger.com)
 * philip[at]helger[dot]com
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *         http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package com.helger.photon.bootstrap5.utils;

import java.io.Serializable;

import org.jspecify.annotations.NonNull;

import com.helger.annotation.concurrent.NotThreadSafe;
import com.helger.annotation.style.ReturnsMutableCopy;
import com.helger.base.enforce.ValueEnforcer;
import com.helger.html.css.ICSSClassProvider;
import com.helger.photon.bootstrap5.grid.EBootstrapBreakpoint;

/**
 * Utility class to build a generic spacing.
 *
 * @author Philip Helger
 * @since 1.1.0 - renamed from <code>BootstrapSpacingBuilder</code>
 */
@NotThreadSafe
public class BootstrapSpacingSpec implements ICSSClassProvider, Serializable
{
  private EBootstrapSpacingPropertyType m_eProperty = EBootstrapSpacingPropertyType.MARGIN;
  private EBootstrapSpacingSideType m_eSide = EBootstrapSpacingSideType.ALL;
  private EBootstrapBreakpoint m_eGrid = EBootstrapBreakpoint.XS;
  private int m_nSize = -1;

  public BootstrapSpacingSpec ()
  {}

  /**
   * Set the property type. Default is "margin".
   *
   * @param eProperty
   *        Property type. May not be <code>null</code>.
   * @return this for chaining
   */
  @NonNull
  public BootstrapSpacingSpec property (@NonNull final EBootstrapSpacingPropertyType eProperty)
  {
    ValueEnforcer.notNull (eProperty, "Property");
    m_eProperty = eProperty;
    return this;
  }

  /**
   * Set the edge type. Default is "all".
   *
   * @param eSide
   *        Edge type. May not be <code>null</code>.
   * @return this for chaining
   */
  @NonNull
  public BootstrapSpacingSpec side (@NonNull final EBootstrapSpacingSideType eSide)
  {
    ValueEnforcer.notNull (eSide, "Side");
    m_eSide = eSide;
    return this;
  }

  /**
   * Set the grid type. Default is "xs" which means valid for all.
   *
   * @param eGrid
   *        Grid type. May not be <code>null</code>.
   * @return this for chaining
   */
  @NonNull
  public BootstrapSpacingSpec grid (@NonNull final EBootstrapBreakpoint eGrid)
  {
    ValueEnforcer.notNull (eGrid, "Grid");
    m_eGrid = eGrid;
    return this;
  }

  /**
   * Number of grid elements to "margin" and "padding" (0 = x*0, 1 = x*.25, 2 = x*.5, 3 = x*1, 4 =
   * x*1.5, 5 = x*3)
   *
   * @param nSize
   *        Size from 0 to 5 ("-1" for "auto" is not allowed here)
   * @return this for chaining
   * @see #sizeAuto() for automatic
   */
  @NonNull
  public BootstrapSpacingSpec size (final int nSize)
  {
    ValueEnforcer.isBetweenInclusive (nSize, "Size", 0, 5);
    m_nSize = nSize;
    return this;
  }

  /**
   * Think of it as a shortcut for <code>size (-1)</code> even though this wont work
   *
   * @return this for chaining
   * @see #size(int)
   */
  @NonNull
  public BootstrapSpacingSpec sizeAuto ()
  {
    m_nSize = -1;
    return this;
  }

  @NonNull
  public String getCSSClass ()
  {
    String ret = m_eProperty.getCSSClassNamePart () +
                 m_eSide.getCSSClassNamePart () +
                 m_eGrid.getCSSClassNamePart () +
                 '-';
    if (m_nSize == -1)
      ret += "auto";
    else
      ret += m_nSize;
    return ret;
  }

  @NonNull
  @ReturnsMutableCopy
  public static BootstrapSpacingSpec createMargin ()
  {
    return new BootstrapSpacingSpec ().property (EBootstrapSpacingPropertyType.MARGIN);
  }

  @NonNull
  @ReturnsMutableCopy
  public static BootstrapSpacingSpec createPadding ()
  {
    return new BootstrapSpacingSpec ().property (EBootstrapSpacingPropertyType.PADDING);
  }
}
