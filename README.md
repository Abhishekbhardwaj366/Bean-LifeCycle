This project provides a practical demonstration of the complete Spring Bean Lifecycle managed by the Spring IoC Container. 
It explains every important phase involved in creating, configuring, initializing, and destroying a bean, 
along with the callback mechanisms provided by Spring.

Topics Covered
Bean Definition Loading
Bean Instantiation
Dependency Injection (Setter/Constructor Injection)
Aware Interfaces
BeanNameAware
BeanClassLoaderAware
BeanFactoryAware
EnvironmentAware
EmbeddedValueResolverAware
ApplicationEventPublisherAware
MessageSourceAware
ApplicationStartupAware
ApplicationContextAware
ResourceLoaderAware
BeanPostProcessor
postProcessBeforeInitialization()
postProcessAfterInitialization()


Initialization Callbacks
@PostConstruct
InitializingBean.afterPropertiesSet()
Custom init-method
Bean Ready for Use

Destruction Callbacks
@PreDestroy
DisposableBean.destroy()
Custom destroy-method
Spring IoC Container Shutdown
Complete Bean Lifecycle Execution Flow


Learning Outcomes
Understand how the Spring IoC Container manages bean creation and destruction.
Learn the execution order of all lifecycle callbacks.
Explore the purpose of Aware interfaces and BeanPostProcessor.
Compare annotation-based, interface-based, and XML/Java configuration lifecycle callbacks.
Gain interview-ready knowledge of the complete Spring Bean Lifecycle.

