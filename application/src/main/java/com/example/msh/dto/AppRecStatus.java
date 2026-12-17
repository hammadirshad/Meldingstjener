package com.example.msh.dto;

/**
 * Application receipt status.
 * - Ok = "Ok"
 * - Rejected = "Avvist"
 * - OkErrorInMessagePart = "Ok, feil i delmelding" (not supported as of now)
 */
public enum AppRecStatus {
    Ok,
    Rejected,
    OkErrorInMessagePart
}