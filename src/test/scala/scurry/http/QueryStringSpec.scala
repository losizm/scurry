/*
 * Copyright 2023 Carlos Conyers
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *   http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package scurry.http

import groovy.lang.GroovyShell

class QueryStringSpec extends org.scalatest.flatspec.AnyFlatSpec:
  private val sh = GroovyShell()

  it should "create query string" in {
    val q = sh.evaluate("""
      new scurry.http.QueryString(
        userId: 500,
        userName: 'me',
        groupNames: ['staff', 'admin', 'sudo'],
        groupIds: [100, 200, 300]
      )
    """).asInstanceOf[QueryString]

    assert(q.get("userId") == "500")
    assert(q.getInteger("userId") == 500)
    assert(q.getLong("userId") == 500L)
    assert(q.getValues("userId").size == 1)
    assert(q.getValues("userId").get(0) == "500")

    assert(q.get("userName") == "me")
    assert(q.getValues("userName").size == 1)
    assert(q.getValues("userName").get(0) == "me")

    assert(q.get("groupNames") == "staff")
    assert(q.getValues("groupNames").size == 3)
    assert(q.getValues("groupNames").get(0) == "staff")
    assert(q.getValues("groupNames").get(1) == "admin")
    assert(q.getValues("groupNames").get(2) == "sudo")

    assert(q.get("groupIds") == "100")
    assert(q.getValues("groupIds").size == 3)
    assert(q.getValues("groupIds").get(0) == "100")
    assert(q.getValues("groupIds").get(1) == "200")
    assert(q.getValues("groupIds").get(2) == "300")

    assert(q.getIntegerValues("groupIds").size == 3)
    assert(q.getIntegerValues("groupIds").get(0) == 100)
    assert(q.getIntegerValues("groupIds").get(1) == 200)
    assert(q.getIntegerValues("groupIds").get(2) == 300)

    assert(q.getLongValues("groupIds").size == 3)
    assert(q.getLongValues("groupIds").get(0) == 100L)
    assert(q.getLongValues("groupIds").get(1) == 200L)
    assert(q.getLongValues("groupIds").get(2) == 300L)
  }
