/*
╔════════════════════════════════════════════════════════════════════════════════════╗
║                                                                                    ║
║   Copyright (c) 2020-26 https://prrvchr.github.io                                  ║
║                                                                                    ║
║   This Source Code Form is subject to the terms of the Mozilla Public              ║
║   License, v. 2.0. If a copy of the MPL was not distributed with this              ║
║   file, You can obtain one at https://mozilla.org/MPL/2.0/.                        ║
║                                                                                    ║
╚════════════════════════════════════════════════════════════════════════════════════╝
*/
package io.github.prrvchr.carddav.scribe;


import java.util.List;

import com.github.mangstadt.vinnie.io.VObjectPropertyValues;

import ezvcard.VCardDataType;
import ezvcard.VCardVersion;
import ezvcard.io.ParseContext;
import ezvcard.io.scribe.VCardPropertyScribe;
import ezvcard.io.text.WriteContext;
import ezvcard.parameter.VCardParameters;
import io.github.prrvchr.carddav.property.Organization;


public final class OrganizationScribe extends VCardPropertyScribe<Organization> {

    public OrganizationScribe() {
        super(Organization.class, "ORG");
    }

    @Override
    protected VCardDataType _defaultDataType(VCardVersion version) {
        return VCardDataType.TEXT;
    }

    @Override
    protected String _writeText(Organization property, WriteContext context) {
        boolean escapeCommas = context.getVersion() != VCardVersion.V2_1;
        return VObjectPropertyValues.writeSemiStructured(property.getValues(), escapeCommas,
                                                         context.isIncludeTrailingSemicolons());
    }

    @Override
    protected Organization _parseText(String value, VCardDataType dataType,
                                      VCardParameters parameters, ParseContext context) {
        Organization property = new Organization();

        List<String> values = VObjectPropertyValues.parseSemiStructured(value);
        property.getValues().addAll(values);

        return property;
    }

}
