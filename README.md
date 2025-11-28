# Bonita Process Integration Tests

Template de projet de tests d'intégration pour les processus Bonita BPM utilisant le Bonita Test Toolkit 3.1.x.

## 📋 Prérequis

- **Java 17** ou supérieur
- **Maven 3.8+**
- **Bonita Runtime** (version 2021.2+ à 2025.1)
  - Accessible via HTTP/HTTPS
  - Avec un utilisateur technique (par défaut: `install/install`)
  - Version Subscription avec licence compatible Test Toolkit

## 🚀 Démarrage Rapide

### 1. Cloner le projet

```bash
git clone git@github.com:bonitasoft-ps/template-test-toolkit.git
cd template-test-toolkit
```

### 2. Ajouter vos processus

Placer vos fichiers `.bar` dans `src/test/resources/processes/`

### 3. Lancer les tests

```bash
# Environnement local (défaut)
mvn clean verify

# Avec URL personnalisée
mvn verify -Dbonita.url=https://your-bonita.com/bonita

# Test spécifique
mvn test -Dtest=MyFirstProcessIT
```

## 📁 Structure du Projet

```
template-test-toolkit/
├── src/test/
│   ├── java/com/company/bonita/tests/
│   │   ├── AbstractProcessTest.java
│   │   └── example/MyFirstProcessIT.java
│   └── resources/
│       ├── processes/              # Vos fichiers .bar ici
│       ├── logback-test.xml
│       └── test.properties
├── context-ai/                     # Documentation pour IA
├── CLAUDE.md
├── AGENTS.md
└── README.md
```

## 📝 Écrire un Test

```java
@DisplayName("My Process Tests")
public class MyProcessIT extends AbstractProcessTest {
    
    private ProcessDefinition process;
    
    @BeforeEach
    void setUp() {
        process = deployProcess("MyProcess--1.0.bar");
    }
    
    @Test
    void should_complete_successfully() {
        ProcessInstance instance = client
            .start(process)
            .with("inputVar", "value")
            .execute();
        
        client.waitForTask(instance, "Task1").execute();
        
        assertThat(instance).isCompleted();
    }
}
```

## 🔧 Configuration

### Profils Maven

- **local** (défaut) : `http://localhost:8080/bonita`
- **test** : Utilise variables d'environnement
- **ci** : Pour CI/CD

### Variables d'Environnement

```bash
export BONITA_URL="https://test.company.com/bonita"
export BONITA_USER="install"
export BONITA_PASSWORD="install"
```

## 📚 Documentation

- [Bonita Test Toolkit](https://documentation.bonitasoft.com/test-toolkit/latest/)
- [CLAUDE.md](./CLAUDE.md) - Guide pour Claude Code
- [AGENTS.md](./AGENTS.md) - Règles pour agents IA
- [context-ai/](./context-ai/) - Documentation détaillée

## 🤝 Contribution

1. Lire `AGENTS.md` pour les règles
2. Consulter `context-ai/` pour l'architecture
3. Écrire les tests avec le pattern AAA
4. Compiler : `mvn clean compile`
5. Tester : `mvn clean verify`

## 📄 Licence

Copyright © Bonitasoft PS

## 👥 Support

Pour toute question, consulter la documentation ou contacter l'équipe PS.
