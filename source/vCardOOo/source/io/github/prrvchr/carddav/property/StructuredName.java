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
package io.github.prrvchr.carddav.property;

import java.util.LinkedHashMap;
import java.util.Map;


public class StructuredName extends ezvcard.property.StructuredName {

    public StructuredName() {
        super();
    }

    public StructuredName(StructuredName original) {
        super(original);
    }

    @Override
    public int hashCode() {
        return super.hashCode();
    }

    @Override
    public boolean equals(Object obj) {
        return super.equals(obj);
    }

    public Map<String, String> getPropertiesValue() {
        Map<String, String> values = new LinkedHashMap<>();
        if (getFamily() != null) {
            values.put("family", getFamily());
        }
        if (getGiven() != null) {
            values.put("given", getGiven());
        }
        if (!getAdditionalNames().isEmpty()) {
            values.put("additional", getAdditionalNames().get(0));
        }
        if (!getPrefixes().isEmpty()) {
            values.put("prefix", getPrefixes().get(0));
        }
        if (!getSuffixes().isEmpty()) {
            values.put("suffix", getSuffixes().get(0));
        }
        return values;
    }

}
