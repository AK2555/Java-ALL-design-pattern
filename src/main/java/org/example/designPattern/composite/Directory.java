package org.example.designPattern.composite;

import java.util.ArrayList;
import java.util.List;

public class Directory implements FileSystem{
    private String directoryName;
    private List<FileSystem> fileSystemList;
    public Directory(String directoryName){
        this.directoryName=directoryName;
        this.fileSystemList=new ArrayList<>();
    }
    public void addFile(FileSystem fileSystem){
        fileSystemList.add(fileSystem);
    }
    @Override
    public void ls() {
        System.out.println("DirectorY Name:"+directoryName);
        for(FileSystem fs: fileSystemList){
            fs.ls();
        }
    }
}
