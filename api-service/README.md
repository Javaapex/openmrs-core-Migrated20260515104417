# api-service

67 service classes, 56 repository classes

**Port:** 8081
**Base package:** `org.api.service`

## Components
- Controllers: TestModuleController
- Services: TestModuleAOPService, TestModuleServiceNoInterface, TestModuleService, TestModuleAOPServiceImpl, TestModuleServiceImpl, AOPConfigTest, Slf4JLogService, MessageSourceService, MessageSourceServiceImpl, DefaultMessageSourceServiceImpl, SchedulerService, JobRunrSchedulerService, LogicService, HL7Service, shouldn, FormService, ConceptService, StorageService, VisitService, DiagnosisService, SerializationService, CohortService, ProgramWorkflowService, PatientService, LocationService, PersonService, OrderSetService, ProviderService, EncounterService, ObsService, DatatypeService, UserService, DomainService, AdministrationService, OrderService, StreamDataService, OrderServiceImpl, OrderSetServiceImpl, DomainServiceImpl, DiagnosisServiceImpl, implements, should, implements, SerializationServiceImpl, ObsServiceImpl, should, should, ConceptServiceImpl, CohortServiceImpl, should, PersonServiceImpl, ProgramWorkflowServiceImpl, should, should, DatatypeServiceImpl, should, should, BaseStorageService, S3StorageService, LocalStorageService, MessageService, AlertService, MessageServiceImpl, should
- Entities: Field, ConceptAttribute, RelationshipType, DrugIngredient, ConceptStateConversion, EncounterType, ProgramAttributeType, ConceptReferenceTermMap, ProviderAttributeType, CohortMembership, DiagnosisAttributeType, ReferralOrder, LocationAttribute, records, Visit, PatientIdentifierType, ConceptName, ConceptProposal, EncounterProvider, User, Privilege, VisitType, OrderGroupAttribute, ProgramWorkflowState, OrderSetAttributeType, represents, CareSetting, ConceptReferenceRange, is, extended, represents, ProviderRole, ConceptMap, FieldAnswer, OrderGroupAttributeType, Program, ConceptSet, LocationTag, AllergyReaction, ConceptDescription, ConceptReferenceTerm, defines, ConceptAttributeType, ConceptSource, TestOrder, DiagnosisAttribute, PersonAttributeType, PersonAttribute, ObsReferenceRange, ConceptClass, FormResource, EncounterRole, OrderAttribute, ConceptMapType, VisitAttributeType, Relationship, numbers, records, Allergy, DrugReferenceMap, VisitAttribute, LocationAttributeType, Order, ConceptNameTag, DrugOrder, OrderType, PatientState, OrderAttributeType, Drug, OrderGroup, ConceptDatatype, Encounter, PatientProgram, ProviderAttribute, Provider, TaskDefinition, represents, HL7InArchive, HL7InError, holds, ClobDatatypeStorage, SerializedObject, OpenmrsRevisionEntity, Template, is
- Repositories: HibernateSchedulerDAO, shouldn, HibernateEncounterDAO, HibernateMedicationDispenseDAO, HibernateContextDAO, should, should, HibernateTemplateDAO, should, for, should, HibernateConditionDAO, should, HibernateLocationDAO, should, HibernateAdministrationDAO, should, HibernateUserDAO, HibernateDiagnosisDAO, HibernateSerializedObjectDAO, HibernatePatientDAO, should, HibernateCohortDAO, should, HibernateAlertDAO

## Build & Run
```bash
mvn clean package -DskipTests
java -jar target/api-service-1.0.0-SNAPSHOT.jar
```