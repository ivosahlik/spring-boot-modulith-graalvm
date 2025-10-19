package cz.ivosahlik.modulith.documentation;

import cz.ivosahlik.modulith.SpringModulithCourseApplication;
import org.junit.jupiter.api.Test;
import org.springframework.modulith.core.ApplicationModules;
import org.springframework.modulith.docs.Documenter;

class DocumentationTests {
    ApplicationModules modules = ApplicationModules.of(SpringModulithCourseApplication.class);

    @Test
    void writeDocumentationSnippets(){
        new Documenter(modules)
                .writeModulesAsPlantUml(Documenter.DiagramOptions.defaults()
                        .withStyle(Documenter.DiagramOptions.DiagramStyle.UML))

                .writeIndividualModulesAsPlantUml(Documenter.DiagramOptions.defaults()
                .withStyle(Documenter.DiagramOptions.DiagramStyle.UML))
                .writeModuleCanvases();



        Documenter.DiagramOptions.defaults()
                .withStyle(Documenter.DiagramOptions.DiagramStyle.UML);
    }
}
