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

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;

import org.junit.Test;

import com.helger.collection.commons.CommonsHashSet;
import com.helger.collection.commons.ICommonsSet;
import com.helger.html.css.ICSSClassProvider;
import com.helger.photon.bootstrap5.CBootstrapCSS;
import com.helger.photon.bootstrap5.grid.EBootstrapBreakpoint;

/**
 * Test class for classes {@link BootstrapSpacingSpec} and {@link BootstrapDisplaySpec}.
 *
 * @author Philip Helger
 */
public final class BootstrapSpacingSpecTest
{
  @Test
  public void testDefault ()
  {
    assertEquals ("m-auto", new BootstrapSpacingSpec ().getCSSClass ());
    assertEquals ("m-auto", BootstrapSpacingSpec.createMargin ().getCSSClass ());
    assertEquals ("p-3", BootstrapSpacingSpec.createPadding ().size (3).getCSSClass ());
    assertEquals ("d-block", new BootstrapDisplaySpec ().getCSSClass ());
  }

  @Test
  public void testAllCombinationsExist () throws Exception
  {
    final ICommonsSet <String> aBootstrap = new CommonsHashSet <> ();
    for (final Field aField : CBootstrapCSS.class.getDeclaredFields ())
      if (Modifier.isStatic (aField.getModifiers ()) && aField.get (null) instanceof final ICSSClassProvider aCSS)
        aBootstrap.add (aCSS.getCSSClass ());

    final BootstrapSpacingSpec aSpacing = new BootstrapSpacingSpec ();
    for (final EBootstrapSpacingPropertyType eProp : EBootstrapSpacingPropertyType.values ())
    {
      aSpacing.property (eProp);
      for (final EBootstrapSpacingSideType eSide : EBootstrapSpacingSideType.values ())
      {
        aSpacing.side (eSide);
        for (final EBootstrapBreakpoint eGrid : EBootstrapBreakpoint.values ())
        {
          aSpacing.grid (eGrid);
          for (final int nSize : new int [] { 0, 1, 2, 3, 4, 5, -1 })
          {
            if (nSize == -1)
            {
              // No "auto" for padding
              if (eProp == EBootstrapSpacingPropertyType.PADDING)
                continue;
              aSpacing.sizeAuto ();
            }
            else
              aSpacing.size (nSize);
            final String sClass = aSpacing.getCSSClass ();
            assertTrue (sClass, aBootstrap.contains (sClass));
          }
        }
      }
    }

    final BootstrapDisplaySpec aDisplay = new BootstrapDisplaySpec ();
    for (final EBootstrapBreakpoint eGrid : EBootstrapBreakpoint.values ())
    {
      aDisplay.grid (eGrid);
      for (final EBootstrapDisplayType eDisplay : EBootstrapDisplayType.values ())
      {
        aDisplay.display (eDisplay);
        final String sClass = aDisplay.getCSSClass ();
        assertTrue (sClass, aBootstrap.contains (sClass));
      }
    }
  }

  @Test
  @SuppressWarnings ("removal")
  public void testDeprecatedBuilder ()
  {
    final BootstrapSpacingBuilder aBuilder = BootstrapSpacingBuilder.createPaddingBuilder ()
                                                                    .side (EBootstrapSpacingSideType.TOP)
                                                                    .size (2);
    assertEquals (BootstrapSpacingSpec.createPadding ()
                                      .side (EBootstrapSpacingSideType.TOP)
                                      .size (2)
                                      .getCSSClass (), aBuilder.getCSSClass ());

    final BootstrapDisplayBuilder aDisplay = new BootstrapDisplayBuilder ().grid (EBootstrapBreakpoint.MD)
                                                                           .display (EBootstrapDisplayType.NONE);
    assertEquals ("d-md-none", aDisplay.getCSSClass ());
  }
}
