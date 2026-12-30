package com.college.marks.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

/**
 * DTO for the Marks Entry form.
 * All five subjects are compulsory and each must be within 0-100.
 */
public class MarksRequest {

    @NotNull @Min(0) @Max(100) private Integer javaMarks;
    @NotNull @Min(0) @Max(100) private Integer dataStructuresMarks;
    @NotNull @Min(0) @Max(100) private Integer mathematicsMarks;
    @NotNull @Min(0) @Max(100) private Integer digitalElectronicsMarks;
    @NotNull @Min(0) @Max(100) private Integer computerNetworksMarks;

    public Integer getJavaMarks() { return javaMarks; }
    public void setJavaMarks(Integer v) { this.javaMarks = v; }
    public Integer getDataStructuresMarks() { return dataStructuresMarks; }
    public void setDataStructuresMarks(Integer v) { this.dataStructuresMarks = v; }
    public Integer getMathematicsMarks() { return mathematicsMarks; }
    public void setMathematicsMarks(Integer v) { this.mathematicsMarks = v; }
    public Integer getDigitalElectronicsMarks() { return digitalElectronicsMarks; }
    public void setDigitalElectronicsMarks(Integer v) { this.digitalElectronicsMarks = v; }
    public Integer getComputerNetworksMarks() { return computerNetworksMarks; }
    public void setComputerNetworksMarks(Integer v) { this.computerNetworksMarks = v; }
}
