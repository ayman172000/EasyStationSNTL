package org.arinfo.easystation.utils.services;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

@Service
@Slf4j
public class UtilsService {
    public static Date stringToDate(String sDate) throws ParseException {
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");

        try {
            Date date =null;
            if(sDate!="")
                dateFormat.parse(sDate);
            return date;
        } catch (ParseException e) {
            throw new ParseException(e.getMessage(),e.getErrorOffset());
        }
    }
}
