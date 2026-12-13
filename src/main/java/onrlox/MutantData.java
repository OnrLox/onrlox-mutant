package onrlox;

import java.util.LinkedHashMap;
import java.util.Map;

// Her mutantin modeli, animasyonu ve skini. Blockbuster kodu bu verileri kullanacak.
public final class MutantData {
    public static final class Entry {
        public final String geo;       // geometry.* identifier
        public final String geoFile;   // models/... dosyasi
        public final String animFile;  // animations/... dosyasi
        public final String skin;      // textures/entity/mutant/<ad>.png

        Entry(String geo, String geoFile, String animFile, String skin) {
            this.geo = geo; this.geoFile = geoFile; this.animFile = animFile; this.skin = skin;
        }
    }

    public static final Map<String, Entry> MUTANTS = new LinkedHashMap<>();
    static {
        MUTANTS.put("OnrLox",       new Entry("geometry.pa_change_meimim",    "models/onrlox/model.geo.json",       "animations/bobby1545.animation.json", "onrlox"));
        MUTANTS.put("Bobby1545",    new Entry("geometry.pa_change_menhsh",    "models/bobby1545/model.geo.json",    "animations/bobby1545.animation.json", "bobby1545"));
        MUTANTS.put("Chris1545",    new Entry("geometry.pa_change_menhsh",    "models/chris1545/model.geo.json",    "animations/bobby1545.animation.json", "chris1545"));
        MUTANTS.put("BoraLo",       new Entry("geometry.pa_change_meimim",    "models/boralo/pa_change_meimim.geo.json", "animations/boralo.animation.json", "boralo"));
        MUTANTS.put("Catalina",     new Entry("geometry.pa_change_menhsh",    "models/catalina/pa_change_menhsh.geo.json", "animations/catalina.animation.json", "catalina"));
        MUTANTS.put("Great Master", new Entry("geometry.pa_change_mekwksndb", "models/greatmaster/pa_change_mekwksndb.geo.json", "animations/greatmaster.animation.json", "greatmaster"));
        MUTANTS.put("UnbraX",       new Entry("geometry.pa_change_menhsh",    "models/bobby1545/model.geo.json",    "animations/bobby1545.animation.json", "unbrax"));
    }

    private MutantData() { }
}
