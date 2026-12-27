/*
 * Copyright (c) 2012, 2018, Werner Keil, Anatole Tresch and others.
 *
 * Licensed under the Apache License, Version 2.0 (the "License"); you may not
 * use this file except in compliance with the License. You may obtain a copy of
 * the License at
 *
 * http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS, WITHOUT
 * WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied. See the
 * License for the specific language governing permissions and limitations under
 * the License.
 *
 * Contributors: @atsticks, @keilw
 */
package org.javamoney.calc.common;

import org.javamoney.moneta.Money;
import org.junit.Test;

import static org.junit.Assert.*;

/**
 * Tests for compouning, including with multiple compounding rounds.
 */
public class CompoundInterestTest {

    /**
     * Of not null.
     *
     * @throws Exception the exception
     */
    @Test
    public void of_notNull() throws Exception {
        CompoundInterest ci = CompoundInterest.of(
                RateAndPeriods.of(0.05,1)
        );
        assertNotNull(ci);
    }

    /**
     * Of correct rate.
     *
     * @throws Exception the exception
     */
    @Test
    public void of_correctRate() throws Exception {
        CompoundInterest ci = CompoundInterest.of(
                RateAndPeriods.of(0.0234,1)
        );
        assertNotNull(ci.getRate());
        assertEquals(ci.getRate(),  Rate.of(0.0234));
        ci = CompoundInterest.of(
                RateAndPeriods.of(0.05,1)
        );
        assertNotNull(ci.getRate());
        assertEquals(ci.getRate(),  Rate.of(0.05));
    }

    /**
     * Of correct periods.
     *
     * @throws Exception the exception
     */
    @Test
    public void of_correctPeriods() throws Exception {
        CompoundInterest ci = CompoundInterest.of(
                RateAndPeriods.of(0.05,1)
        );
        assertEquals(ci.getPeriods(),  1);
        ci = CompoundInterest.of(
                RateAndPeriods.of(0.05,234)
        );
        assertEquals(ci.getPeriods(),  234);
    }

    /**
     * Calculate zero periods.
     *
     * @throws Exception the exception
     */
    @Test
    public void calculate_zeroPeriods() throws Exception {
        CompoundInterest ci = CompoundInterest.of(
                RateAndPeriods.of(0.05,0)
        );
        assertEquals(Money.of(10.03,"CHF").with(ci), Money.of(0,"CHF"));
        assertEquals(Money.of(0,"CHF").with(ci), Money.of(0,"CHF"));
        assertEquals(Money.of(-20.45,"CHF").with(ci), Money.of(0,"CHF"));
    }

    /**
     * Calculate one periods.
     *
     * @throws Exception the exception
     */
    @Test
    public void calculate_onePeriods() throws Exception {
        CompoundInterest ci = CompoundInterest.of(
                RateAndPeriods.of(0.05,1)
        );
        assertEquals(Money.of(1,"CHF").with(ci),Money.of(0.05,"CHF"));
        assertEquals(Money.of(0,"CHF").with(ci),Money.of(0,"CHF"));
        assertEquals(Money.of(-1,"CHF").with(ci),Money.of(-0.05,"CHF"));
    }

    /**
     * Calculate two periods.
     *
     * @throws Exception the exception
     */
    @Test
    public void calculate_twoPeriods() throws Exception {
        CompoundInterest ci = CompoundInterest.of(
                RateAndPeriods.of(0.05,2)
        );
         assertEquals(Money.of(1,"CHF").with(ci),Money.of(0.1025,"CHF"));
        assertEquals(Money.of(0,"CHF").with(ci),Money.of(0,"CHF"));
        assertEquals(Money.of(-1,"CHF").with(ci),Money.of(-0.1025,"CHF"));
    }

    /**
     * Apply.
     *
     * @throws Exception the exception
     */
    @Test
    public void apply() throws Exception {
        CompoundInterest ci = CompoundInterest.of(
                RateAndPeriods.of(0.05,2)
        );
        assertEquals(ci.apply(Money.of(1,"CHF")),Money.of(0.1025,"CHF"));
    }

    @Test
    public void apply_With24Compoundings() {
        RateAndPeriods terms = RateAndPeriods.of(0.1, 10);
        Money principal = Money.of(1, "CHF");
        assertEquals(CompoundInterest.calculate(principal, terms, 24),
                CompoundInterest.of(terms, 24).apply(principal));
    }

    @Test
    public void apply_WithMultipleCompoundings() {
        CompoundInterest ci = CompoundInterest.of(RateAndPeriods.of(0.10, 1), 2);
        Money principal = Money.of(100, "CHF");
        assertEquals(Money.of(10.25, "CHF"), ci.apply(principal));
        assertEquals(Money.of(10.25, "CHF"), principal.with(ci));
    }

    /**
     * Test to string.
     *
     * @throws Exception the exception
     */
    @Test
    public void test_toString() throws Exception {
        CompoundInterest ci = CompoundInterest.of(
                RateAndPeriods.of(0.05,100)
        );
        assertEquals("CompoundInterest{\n" +
                " RateAndPeriods{\n" +
                "  rate=Rate[0.05]\n" +
                "  periods=100},\n" +
                " timesCompounded=1}",ci.toString());
    }
}