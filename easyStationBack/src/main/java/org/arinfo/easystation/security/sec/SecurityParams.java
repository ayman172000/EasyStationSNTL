package org.arinfo.easystation.security.sec;

public interface SecurityParams {
    public static final String JWT_HEADER_NAME="Authorization";
    public static final String SECRET="easy@station.net";
    public static final long EXPIRATION=86400000 ;
    public static final long REFRESH_EXPIRATION=86400000 ;

    public static final String HEADER_PREFIX="Bearer ";
}
