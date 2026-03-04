package za.co.dante;

import java.io.File;
import java.net.URL;

import com.fasterxml.jackson.dataformat.xml.XmlMapper;

public class FileHandler {

  private final XmlMapper xmlMapper;

    public FileHandler() {
        this.xmlMapper = new XmlMapper();
    }

    // Load local XML file
    public Recipe loadLocalXml(String path) throws Exception {
        return xmlMapper.readValue(new File(path), Recipe.class);
    }

    // Load XML from URL
    public Recipe loadRemoteXml(String url) throws Exception {
        return xmlMapper.readValue(new URL(url), Recipe.class);
    }

}
