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

# General configuration
g_extension = 'vCardOOo'
g_identifier = f'io.github.prrvchr.{g_extension}'
g_protocol = 'sdbc:address:vcard'
g_implementation = f'{g_identifier}.Driver'
g_basename = 'Driver'

g_scheme = 'https://'
g_host = 'nextcloud'

g_page = 100
g_member = 1000
g_admin = False
g_compact = 100

g_group = 'all'
g_filter = 'USER_CONTACT_GROUP'
g_timestamp = '%Y-%m-%dT%H:%M:%S.00'
g_db_timestamp = 'YYYY-MM-DD"T"HH24:MI:SS.FFFFFFFFFFFF"Z"'

g_defaultlog = f'{g_identifier}.Driver'
g_synclog = f'{g_identifier}.Replicator'
g_errorlog = f'{g_identifier}.Error'

g_version = '1.5.0'
