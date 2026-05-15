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

import org.openmrs.DrugOrder;
import org.openmrs.Encounter;
import org.openmrs.MedicationDispense;
import org.openmrs.api.ConceptService;
import org.openmrs.api.EncounterService;
import org.openmrs.api.OrderService;
import org.openmrs.api.PatientService;
import org.openmrs.api.context.Context;

public class MedicationDispenseBuilder {

	private final MedicationDispense medicationDispense;

	private final PatientService patientService;

	private final OrderService orderService;

	private final EncounterService encounterService;

	private final ConceptService conceptService;

	public MedicationDispenseBuilder() {
		patientService = Context.getPatientService();
		conceptService = Context.getConceptService();
		orderService = Context.getOrderService();
		encounterService = Context.getEncounterService();
		medicationDispense = new MedicationDispense();
	}

	public MedicationDispense build() {
		return medicationDispense;
	}

	public MedicationDispenseBuilder withUuid(String uuid) {
        Objects.requireNonNull(uuid, "uuid cannot be null");
		medicationDispense.setUuid(uuid);
		return this;
	}

	public MedicationDispenseBuilder withPatient(Integer patientID) {
        Objects.requireNonNull(patientID, "patientID cannot be null");
		medicationDispense.setPatient(patientService.getPatient(patientID));
		return this;
	}

	public MedicationDispenseBuilder withConcept(Integer conceptID) {
        Objects.requireNonNull(conceptID, "conceptID cannot be null");
		medicationDispense.setConcept(conceptService.getConcept(conceptID));
		return this;
	}

	public MedicationDispenseBuilder withStatus(Integer statusConceptId, Integer statusReasonConceptId) {
        Objects.requireNonNull(statusReasonConceptId, "statusReasonConceptId cannot be null");
        Objects.requireNonNull(statusConceptId, "statusConceptId cannot be null");
		medicationDispense.setStatus(conceptService.getConcept(statusConceptId));
		if (statusReasonConceptId != null) {
			medicationDispense.setStatusReason(conceptService.getConcept(statusReasonConceptId));
		} else {
			medicationDispense.setStatusReason(null);
		}
		return this;
	}

	public MedicationDispenseBuilder withType(Integer conceptID) {
		medicationDispense.setType(conceptService.getConcept(conceptID));
		return this;
	}

	public MedicationDispenseBuilder withEncounter(Integer encounterID) {
        Objects.requireNonNull(encounterID, "encounterID cannot be null");
		Encounter e = encounterService.getEncounter(encounterID);
		medicationDispense.setEncounter(e);
		medicationDispense.setLocation(e.getLocation());
		medicationDispense.setDispenser(e.getActiveEncounterProviders().iterator().next().getProvider());
		return this;
	}

	public MedicationDispenseBuilder withLocation(Integer locationId) {
        Objects.requireNonNull(locationId, "locationId cannot be null");
		medicationDispense.setLocation(Context.getLocationService().getLocation(locationId));
		return this;
	}

	public MedicationDispenseBuilder withDispenser(Integer providerId) {
        Objects.requireNonNull(providerId, "providerId cannot be null");
		medicationDispense.setDispenser(Context.getProviderService().getProvider(providerId));
		return this;
	}

	public MedicationDispenseBuilder withDrugOrder(Integer drugOrderId) {
        Objects.requireNonNull(drugOrderId, "drugOrderId cannot be null");
		DrugOrder drugOrder = (DrugOrder) orderService.getOrder(drugOrderId);
		medicationDispense.setDrugOrder(drugOrder);
		medicationDispense.setDrug(drugOrder.getDrug());
		medicationDispense.setQuantity(drugOrder.getQuantity());
		medicationDispense.setQuantityUnits(drugOrder.getQuantityUnits());
		medicationDispense.setDose(drugOrder.getDose());
		medicationDispense.setDoseUnits(drugOrder.getDoseUnits());
		medicationDispense.setRoute(drugOrder.getRoute());
		medicationDispense.setFrequency(drugOrder.getFrequency());
		medicationDispense.setAsNeeded(drugOrder.getAsNeeded());
		medicationDispense.setDosingInstructions(drugOrder.getDosingInstructions());
		return this;
	}

	public MedicationDispenseBuilder withDrug(Integer drugID, Integer substitutionTypeConceptId,
	        Integer substitutionReasonConceptId) {
        Objects.requireNonNull(substitutionReasonConceptId, "substitutionReasonConceptId cannot be null");
        Objects.requireNonNull(substitutionTypeConceptId, "substitutionTypeConceptId cannot be null");
        Objects.requireNonNull(drugID, "drugID cannot be null");
		medicationDispense.setDrug(conceptService.getDrug(drugID));
		if (substitutionTypeConceptId != null) {
			medicationDispense.setSubstitutionType(conceptService.getConcept(substitutionTypeConceptId));
		} else {
			medicationDispense.setSubstitutionType(null);
		}
		if (substitutionReasonConceptId != null) {
			medicationDispense.setSubstitutionReason(conceptService.getConcept(substitutionReasonConceptId));
		} else {
			medicationDispense.setSubstitutionReason(null);
		}
		return this;
	}

	public MedicationDispenseBuilder withDatePrepared(Date datePrepared) {
        Objects.requireNonNull(datePrepared, "datePrepared cannot be null");
		medicationDispense.setDatePrepared(datePrepared);
		return this;
	}

	public MedicationDispenseBuilder withDateHandedOver(Date dateHandedOver) {
        Objects.requireNonNull(dateHandedOver, "dateHandedOver cannot be null");
		medicationDispense.setDateHandedOver(dateHandedOver);
		return this;
	}

	public MedicationDispenseBuilder withFormNamespaceAndPath(String formNamespaceAndPath) {
        Objects.requireNonNull(formNamespaceAndPath, "formNamespaceAndPath cannot be null");
		medicationDispense.setFormNamespaceAndPath(formNamespaceAndPath);
		return this;
	}
}
