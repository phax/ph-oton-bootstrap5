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
package com.helger.photon.bootstrap5.alert;

import static com.helger.photon.bootstrap5.mock.BootstrapTestHelper.getAsHTMLString;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

import com.helger.html.hc.html.textlevel.HCI;

/**
 * Test class for class {@link BootstrapCollapsibleBox}.
 *
 * @author Philip Helger
 */
public final class BootstrapCollapsibleBoxTest
{
  @Test
  public void testCollapsed ()
  {
    final BootstrapCollapsibleBox aBox = new BootstrapCollapsibleBox (EBootstrapAlertType.INFO);
    aBox.getHeader ().addChild ("Header");
    aBox.getBody ().addChild ("Body");
    assertFalse (aBox.isExpanded ());

    final String sHTML = getAsHTMLString (aBox);
    assertTrue (sHTML, sHTML.startsWith ("<div class=\"alert alert-info\" role=\"alert\">"));
    assertTrue (sHTML, sHTML.contains ("ph-collapsible-box-toggle"));
    assertTrue (sHTML, sHTML.contains (" collapsed"));
    assertTrue (sHTML, sHTML.contains ("aria-expanded=\"false\""));
    assertTrue (sHTML, sHTML.contains ("data-bs-toggle=\"collapse\""));
    assertTrue (sHTML, sHTML.contains ("<span>Header</span>"));
    assertTrue (sHTML, sHTML.contains ("ph-collapsible-box-chevron-default"));
    assertTrue (sHTML, sHTML.contains ("class=\"collapse\""));
    assertTrue (sHTML, sHTML.contains ("<div class=\"mt-2\">Body</div>"));
  }

  @Test
  public void testExpandedWithIcon ()
  {
    final BootstrapCollapsibleBox aBox = new BootstrapCollapsibleBox (EBootstrapAlertType.WARNING).setExpanded (true)
                                                                                                    .setChevronIcon (new HCI ().addChild ("v"));
    aBox.getBody ().addChild ("Body");
    assertTrue (aBox.isExpanded ());

    final String sHTML = getAsHTMLString (aBox);
    assertTrue (sHTML, sHTML.contains ("alert-warning"));
    assertFalse (sHTML, sHTML.contains (" collapsed"));
    assertTrue (sHTML, sHTML.contains ("aria-expanded=\"true\""));
    assertTrue (sHTML, sHTML.contains ("class=\"collapse show\""));
    assertFalse (sHTML, sHTML.contains ("ph-collapsible-box-chevron-default"));
    assertTrue (sHTML, sHTML.contains ("<i>v</i>"));

    // Back to collapsed
    aBox.setExpanded (false).setChevronIcon (null);
    final String sHTML2 = getAsHTMLString (aBox);
    assertTrue (sHTML2, sHTML2.contains (" collapsed"));
    assertTrue (sHTML2, sHTML2.contains ("ph-collapsible-box-chevron-default"));
    assertFalse (sHTML2, sHTML2.contains ("collapse show"));
  }
}
