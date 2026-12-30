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

import ezvcard.parameter.AddressType;


public class Address extends ezvcard.property.Address {

    public Address() {
        super();
    }

    public Address(Address original) {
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
        if (getPoBox() != null) {
            values.put("poBox", getPoBox());
        }
        if (getExtendedAddress() != null) {
            values.put("extendedAddress", getExtendedAddress());
        }
        if (getStreetAddress() != null) {
            values.put("streetAddress", getStreetAddress());
        }
        if (getLocality() != null) {
            values.put("locality", getLocality());
        }
        if (getRegion() != null) {
            values.put("region", getRegion());
        }
        if (getPostalCode() != null) {
            values.put("postalCode", getPostalCode());
        }
        if (getCountry() != null) {
            values.put("country", getCountry());
        }
        return values;
    }

    public String[] getPropertyTypes() {
        List<String> types = new ArrayList<String>();
        for (AddressType type : getTypes()) {
            types.add(type.getValue());
        }
        return types.toArray(new String[0]);
    }

}
