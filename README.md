# Basic initialization
java -jar bootbase-cli.jar init --package com.example.demo

# With custom directory
java -jar bootbase-cli.jar init --package com.mycompany.api --directory /path/to/project

# Dry run to see what would be created
java -jar bootbase-cli.jar init --package com.example.demo --dry-run

# Add JPA structure to existing project
java -jar bootbase-cli.jar add-jpa --package com.example.demo

This implementation provides:

✅ **Smart dependency detection** from pom.xml  
✅ **Modular template system** for easy extension  
✅ **Professional CLI interface** with help and error handling  
✅ **Dry-run capability** to preview changes  
✅ **Multiple dependency support** (JPA, Kafka, AOP, Security)  
✅ **Template placeholders** for dynamic content  
✅ **Proper error handling** and user feedback  
✅ **Extensible architecture** for adding new commands