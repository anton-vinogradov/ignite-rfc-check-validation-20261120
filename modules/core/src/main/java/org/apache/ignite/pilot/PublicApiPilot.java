/*
 * Licensed to the Apache Software Foundation (ASF) under one or more
 * contributor license agreements.  See the NOTICE file distributed with
 * this work for additional information regarding copyright ownership.
 * The ASF licenses this file to You under the Apache License, Version 2.0
 * (the "License"); you may not use this file except in compliance with
 * the License.  You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package org.apache.ignite.pilot;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import org.apache.ignite.lang.IgniteExperimental;

/** Sample declarations for checking changes to the Java API. */
public abstract class PublicApiPilot<Item> extends PilotStore<String> implements PilotLimits, PilotDefaults {
    public static final int PAGE_SIZE = 20;

    public abstract Item read(int index);

    public Item copy(Item item) {
        Item result = item;

        return result;
    }

    @Deprecated
    public abstract void reset();

    @IgniteExperimental
    public abstract int estimate();

    @IgniteExperimental
    public abstract void preview();

    public enum Mode {
        FAST, SAFE
    }

    public record Range(int start, int end) {}

    @Target(ElementType.METHOD)
    @Retention(RetentionPolicy.CLASS)
    public @interface Retry {
        int attempts() default 2;
    }
}

abstract class PilotStore<Value> {
    public abstract Value first();

    public class Entry {
        public Value value;
    }
}

interface PilotLimits {
    int MAX_SIZE = 100;
}

interface PilotDefaults {
    int MAX_SIZE = 200;
}
