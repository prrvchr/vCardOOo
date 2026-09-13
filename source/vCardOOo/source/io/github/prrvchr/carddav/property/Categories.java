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
import java.util.List;


public class Categories extends ezvcard.property.Categories {

    public Categories() { }

    public Categories(Categories original) {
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

    public String[] getPropertyCategories() {
        List<String> groups = new ArrayList<String>();
        for (String group : getValues()) {
            groups.add(group);
        }
        return groups.toArray(new String[0]);
    }

}
