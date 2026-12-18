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

import org.jspecify.annotations.NonNull;

import com.helger.annotation.concurrent.NotThreadSafe;
import com.helger.photon.bootstrap5.grid.EBootstrapBreakpoint;

/**
 * Utility class to build a display class based on {@link EBootstrapBreakpoint} and
 * {@link EBootstrapDisplayType}.
 *
 * @author Philip Helger
 * @deprecated Use {@link BootstrapDisplaySpec} instead
 */
@NotThreadSafe
@Deprecated (forRemoval = true, since = "1.1.0")
public class BootstrapDisplayBuilder extends BootstrapDisplaySpec
{
  public BootstrapDisplayBuilder ()
  {}

  @Override
  @NonNull
  public BootstrapDisplayBuilder grid (@NonNull final EBootstrapBreakpoint eGrid)
  {
    super.grid (eGrid);
    return this;
  }

  @Override
  @NonNull
  public BootstrapDisplayBuilder display (@NonNull final EBootstrapDisplayType eDisplay)
  {
    super.display (eDisplay);
    return this;
  }
}
