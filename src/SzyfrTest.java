import com.sun.nio.sctp.Association;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.testng.asserts.Assertion;

import static org.junit.jupiter.api.Assertions.*;

class SzyfrTest {
    @Test
    void SzyfrujPuste(){
        Assertions.assertEquals("" , Szyfr.SzyrujKwadratem(""));
    }
    @Test
    void SzyfrujJednaLitere(){
        Assertions.assertEquals("a" , Szyfr.SzyrujKwadratem("a"));
    }
    @Test
    void SzyfrujSlowo2x2Listery(){
        Assertions.assertEquals("peis" , Szyfr.SzyrujKwadratem("pies"));
    }
    @Test
    void SzyfrujSlowo3x3Listery(){
        Assertions.assertEquals("pgmrr_oa_" , Szyfr.SzyrujKwadratem("program"));
    }
    @Test
    void SzyfrujSlowo4x4Listery(){
        Assertions.assertEquals("prs_rat_oma_gi__" , Szyfr.SzyrujKwadratem("programista"));
    }
}