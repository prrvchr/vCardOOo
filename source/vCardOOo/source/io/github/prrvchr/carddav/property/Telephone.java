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

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import ezvcard.parameter.TelephoneType;
import ezvcard.util.TelUri;


public class Telephone extends ezvcard.property.Telephone {

    public Telephone(String value) {
        super(value);
    }

    public Telephone(TelUri uri) {
        super(uri);
    }

    public Telephone(Telephone original) {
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
        if (getText() != null) {
            values.put("text", getText());
        }
        return values;
    }

    public String[] getPropertyTypes() {
        List<String> types = new ArrayList<String>();
        for (TelephoneType type : getTypes()) {
            types.add(type.getValue());
        }
        return types.toArray(new String[0]);
    }

}
