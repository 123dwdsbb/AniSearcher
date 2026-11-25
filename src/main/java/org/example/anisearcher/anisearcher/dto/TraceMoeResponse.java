package org.example.anisearcher.anisearcher.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.example.anisearcher.anisearcher.pojo.TraceMoeResult;

import java.util.List;


@Data
@NoArgsConstructor
@AllArgsConstructor
public class TraceMoeResponse {
    private String error;
    private List<TraceMoeResult> result;
}
