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
import com.helger.base.enforce.ValueEnforcer;
import com.helger.html.css.ICSSClassProvider;
import com.helger.photon.bootstrap5.grid.EBootstrapBreakpoint;

/**
 * Utility class to build a display class based on {@link EBootstrapBreakpoint} and
 * {@link EBootstrapDisplayType}.
 *
 * @author Philip Helger
 * @since 1.1.0 - renamed from <code>BootstrapDisplayBuilder</code>
 */
@NotThreadSafe
public class BootstrapDisplaySpec implements ICSSClassProvider, Serializable
{
  private EBootstrapBreakpoint m_eGrid = EBootstrapBreakpoint.XS;
  private EBootstrapDisplayType m_eDisplay = EBootstrapDisplayType.BLOCK;

  public BootstrapDisplaySpec ()
  {}

  /**
   * Set the grid type. Default is "xs" which means valid for all.
   *
   * @param eGrid
   *        Grid type. May not be <code>null</code>.
   * @return this for chaining
   */
  @NonNull
  public BootstrapDisplaySpec grid (@NonNull final EBootstrapBreakpoint eGrid)
  {
    ValueEnforcer.notNull (eGrid, "GridType");
    m_eGrid = eGrid;
    return this;
  }

  /**
   * Set the display type. Default is "block".
   *
   * @param eDisplay
   *        Display type. May not be <code>null</code>.
   * @return this for chaining
   */
  @NonNull
  public BootstrapDisplaySpec display (@NonNull final EBootstrapDisplayType eDisplay)
  {
    ValueEnforcer.notNull (eDisplay, "eDisplay");
    m_eDisplay = eDisplay;
    return this;
  }

  @NonNull
  public String getCSSClass ()
  {
    return "d" + m_eGrid.getCSSClassNamePart () + "-" + m_eDisplay.getCSSClassNamePart ();
  }
}
