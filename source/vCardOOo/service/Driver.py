#!
# -*- coding: utf-8 -*-

"""
╔════════════════════════════════════════════════════════════════════════════════════╗
║                                                                                    ║
║   Copyright (c) 2020-26 https://prrvchr.github.io                                  ║
║                                                                                    ║
║   This Source Code Form is subject to the terms of the Mozilla Public              ║
║   License, v. 2.0. If a copy of the MPL was not distributed with this              ║
║   file, You can obtain one at https://mozilla.org/MPL/2.0/.                        ║
║                                                                                    ║
╚════════════════════════════════════════════════════════════════════════════════════╝
"""

import unohelper

from vcard.driver import Driver as DriverBase

from vcard.logger.helper import getLogger

from vcard.configuration import g_defaultlog
from vcard.configuration import g_basename

from threading import Lock

# pythonloader looks for a static g_ImplementationHelper variable
g_ImplementationHelper = unohelper.ImplementationHelper()
g_ImplementationName = 'io.github.prrvchr.vCardOOo.Driver'
g_ServiceNames = ('io.github.prrvchr.vCardOOo.Driver',
                  'com.sun.star.sdbc.Driver',
                  'com.sun.star.sdbcx.Driver')


class Driver():
    def __new__(cls, ctx, *_args, **_kwargs):
        if cls._instance is None:
            with cls._lock:
                if cls._instance is None:
                    logger = getLogger(ctx, g_defaultlog, g_basename)
                    cls._instance = DriverBase(ctx, logger, g_ImplementationName, g_ServiceNames)
        return cls._instance

    _instance = None
    _lock = Lock()


g_ImplementationHelper.addImplementation(Driver,                          # UNO object class
                                         g_ImplementationName,            # Implementation name
                                         g_ServiceNames)                  # List of implemented services
