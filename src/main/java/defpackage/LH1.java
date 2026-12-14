package defpackage;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class LH1 {
    public static final LH1 a = new LH1();
    public static final List b = AbstractC6820pM.i("chess", "ludo", "snakes", "carrom");
    public static volatile Map c = R50.O;

    public final synchronized void a(String str, InterfaceC3977ej1 interfaceC3977ej1) {
        Map mapSingletonMap;
        Map map = c;
        if (map.isEmpty()) {
            mapSingletonMap = Collections.singletonMap(str, interfaceC3977ej1);
        } else {
            LinkedHashMap linkedHashMap = new LinkedHashMap(map);
            linkedHashMap.put(str, interfaceC3977ej1);
            mapSingletonMap = linkedHashMap;
        }
        c = mapSingletonMap;
    }
}
