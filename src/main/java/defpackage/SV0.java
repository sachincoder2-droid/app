package defpackage;

import java.util.Comparator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class SV0 implements Comparator {
    public final /* synthetic */ int a;
    public final /* synthetic */ Map b;

    public /* synthetic */ SV0(Map map, int i) {
        this.a = i;
        this.b = map;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        Double dA;
        Double dA2;
        switch (this.a) {
            case 0:
                String str = ((C5771lR2) obj2).a;
                Map map = this.b;
                C0029Ag2 c0029Ag2 = (C0029Ag2) map.get(str);
                double dDoubleValue = 0.0d;
                Double dValueOf = Double.valueOf(Math.abs((c0029Ag2 == null || (dA2 = c0029Ag2.a()) == null) ? 0.0d : dA2.doubleValue()));
                C0029Ag2 c0029Ag3 = (C0029Ag2) map.get(((C5771lR2) obj).a);
                if (c0029Ag3 != null && (dA = c0029Ag3.a()) != null) {
                    dDoubleValue = dA.doubleValue();
                }
                return B52.c(dValueOf, Double.valueOf(Math.abs(dDoubleValue)));
            default:
                String str2 = ((C3952ee1) obj).f;
                Map map2 = this.b;
                Integer numValueOf = (Integer) map2.get(str2);
                if (numValueOf == null) {
                    numValueOf = Integer.valueOf(map2.size());
                }
                Integer numValueOf2 = (Integer) map2.get(((C3952ee1) obj2).f);
                if (numValueOf2 == null) {
                    numValueOf2 = Integer.valueOf(map2.size());
                }
                return B52.c(numValueOf, numValueOf2);
        }
    }
}
