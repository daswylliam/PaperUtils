package dev.wap.utils.library;

import io.papermc.paper.plugin.loader.PluginLoader;
import io.papermc.paper.plugin.loader.PluginClasspathBuilder;
import io.papermc.paper.plugin.loader.library.impl.MavenLibraryResolver;

import org.bukkit.configuration.file.YamlConfiguration;
import org.eclipse.aether.artifact.DefaultArtifact;
import org.eclipse.aether.graph.Dependency;
import org.eclipse.aether.repository.RemoteRepository;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public final class PaperLibraryLoader implements PluginLoader {

    private static final String MAVEN_CENTRAL =
            "https://repo.maven.apache.org/maven2/";

    @Override
    public void classloader(PluginClasspathBuilder builder) {

        var context = builder.getContext();

        try {
            Path dataDirectory = context.getDataDirectory();
            Files.createDirectories(dataDirectory);

            Path configPath = dataDirectory.resolve("libraries.yml");

            if (Files.notExists(configPath)) {

                try (var jar = new java.util.jar.JarFile(
                        context.getPluginSource().toFile())) {

                    var entry = jar.getJarEntry("libraries.yml");

                    if (entry != null) {
                        try (var input = jar.getInputStream(entry)) {
                            Files.copy(input, configPath);
                        }
                    } else {
                        // Keine Libraries konfiguriert
                        Files.createFile(configPath);
                    }
                }
            }

            YamlConfiguration config =
                    YamlConfiguration.loadConfiguration(
                            configPath.toFile()
                    );

            List<String> libraries =
                    config.getStringList("libraries");

            if (libraries.isEmpty()) {
                context.getLogger().info(
                        "No external libraries configured."
                );
                return;
            }

            MavenLibraryResolver resolver =
                    new MavenLibraryResolver();

            resolver.addRepository(
                    new RemoteRepository.Builder(
                            "central",
                            "default",
                            MAVEN_CENTRAL
                    ).build()
            );

            for (String coordinate : libraries) {

                resolver.addDependency(
                        new Dependency(
                                new DefaultArtifact(coordinate),
                                null
                        )
                );

                context.getLogger().info(
                        "Registered library: " + coordinate
                );
            }

            builder.addLibrary(resolver);

        } catch (Exception exception) {
            throw new IllegalStateException(
                    "Failed to configure plugin libraries!",
                    exception
            );
        }
    }
}