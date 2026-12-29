package com.lionel.library_management_v1.utils;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
@Builder
public class ValidResponse<T> {
    private int status;
    private T data;
}
