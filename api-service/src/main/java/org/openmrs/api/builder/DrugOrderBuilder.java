/**
 * This Source Code Form is subject to the terms of the Mozilla Public License,
 * v. 2.0. If a copy of the MPL was not distributed with this file, You can
 * obtain one at http://mozilla.org/MPL/2.0/. OpenMRS is also distributed under
 * the terms of the Healthcare Disclaimer located at http://openmrs.org/license.
 *
 * Copyright (C) OpenMRS Inc. OpenMRS is a registered trademark and the OpenMRS
 * graphic logo is a trademark of OpenMRS Inc.
 */

package org.openmrs.api.builder;

import java.util.Date;

import org.openmrs.DosingInstructions;
import org.openmrs.DrugOrder;
import org.openmrs.Order;
import org.openmrs.api.ConceptService;
import org.openmrs.api.EncounterService;
import org.openmrs.api.OrderService;
import org.openmrs.api.PatientService;
import org.openmrs.api.context.Context;

public class DrugOrderBuilder {

	private final DrugOrder drugOrder;

	private final PatientService patientService;

	private final OrderService orderService;

	private final EncounterService encounterService;

	private final ConceptService conceptService;

	public DrugOrderBuilder() {
		patientService = Context.getPatientService();
		conceptService = Context.getConceptService();
		orderService = Context.getOrderService();
		encounterService = Context.getEncounterService();
		drugOrder = new DrugOrder();
	}

	public DrugOrder build() {
		return drugOrder;
	}

	public DrugOrderBuilder withDrug(Integer drugID) {
        Objects.requireNonNull(drugID, "drugID cannot be null");
		drugOrder.setDrug(conceptService.getDrug(drugID));
		return this;
	}

	public DrugOrderBuilder withAutoExpireDate(Date autoExpireDate) {
        Objects.requireNonNull(autoExpireDate, "autoExpireDate cannot be null");
		drugOrder.setAutoExpireDate(autoExpireDate);
		return this;
	}

	public DrugOrderBuilder withDosingInstructions(String dosingInstructions) {
        Objects.requireNonNull(dosingInstructions, "dosingInstructions cannot be null");
		drugOrder.setDosingInstructions(dosingInstructions);
		return this;
	}

	public DrugOrderBuilder withDosingType(Class<? extends DosingInstructions> dosingType) {
        Objects.requireNonNull(dosingType, "dosingType cannot be null");
		drugOrder.setDosingType(dosingType);
		return this;
	}

	public DrugOrderBuilder withQuantity(Double quantity) {
        Objects.requireNonNull(quantity, "quantity cannot be null");
		drugOrder.setQuantity(quantity);
		return this;
	}

	public DrugOrderBuilder withQuantityUnits(Integer quantityUnitsID) {
        Objects.requireNonNull(quantityUnitsID, "quantityUnitsID cannot be null");
		drugOrder.setQuantityUnits(conceptService.getConcept(quantityUnitsID));
		return this;
	}

	public DrugOrderBuilder withNumRefills(Integer numRefills) {
        Objects.requireNonNull(numRefills, "numRefills cannot be null");
		drugOrder.setNumRefills(numRefills);
		return this;
	}

	public DrugOrderBuilder withPatient(Integer patientID) {
        Objects.requireNonNull(patientID, "patientID cannot be null");
		drugOrder.setPatient(patientService.getPatient(patientID));
		return this;
	}

	public DrugOrderBuilder withConcept(Integer conceptID) {
        Objects.requireNonNull(conceptID, "conceptID cannot be null");
		drugOrder.setConcept(conceptService.getConcept(conceptID));
		return this;
	}

	public DrugOrderBuilder withCareSetting(Integer careSettingID) {
        Objects.requireNonNull(careSettingID, "careSettingID cannot be null");
		drugOrder.setCareSetting(orderService.getCareSetting(careSettingID));
		return this;
	}

	public DrugOrderBuilder withOrderer(Integer orderID) {
        Objects.requireNonNull(orderID, "orderID cannot be null");
		drugOrder.setOrderer(orderService.getOrder(orderID).getOrderer());
		return this;
	}

	public DrugOrderBuilder withEncounter(Integer encounterID) {
        Objects.requireNonNull(encounterID, "encounterID cannot be null");
		drugOrder.setEncounter(encounterService.getEncounter(encounterID));
		return this;
	}

	public DrugOrderBuilder withDateActivated(Date date) {
        Objects.requireNonNull(date, "date cannot be null");
		drugOrder.setDateActivated(date);
		return this;
	}

	public DrugOrderBuilder withOrderType(Integer orderTypeID) {
        Objects.requireNonNull(orderTypeID, "orderTypeID cannot be null");
		drugOrder.setOrderType(orderService.getOrderType(orderTypeID));
		return this;
	}

	public DrugOrderBuilder withUrgency(Order.Urgency urgency) {
        Objects.requireNonNull(urgency, "urgency cannot be null");
		drugOrder.setUrgency(urgency);
		return this;
	}

	public DrugOrderBuilder withScheduledDate(Date date) {
		drugOrder.setScheduledDate(date);
		return this;
	}
}
