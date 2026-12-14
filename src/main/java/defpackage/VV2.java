package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class VV2 extends Jg3 {
    public final C5791lW2 c;
    public final String d;
    public final int e;
    public final List f;
    public final ArrayList g;
    public final ArrayList h = new ArrayList();
    public boolean i;
    public RA0 j;

    static {
        Ki3.U("WorkContinuationImpl");
    }

    public VV2(C5791lW2 c5791lW2, String str, int i, List list) {
        this.c = c5791lW2;
        this.d = str;
        this.e = i;
        this.f = list;
        this.g = new ArrayList(list.size());
        for (int i2 = 0; i2 < list.size(); i2++) {
            if (i == 1 && ((AbstractC8202uW2) list.get(i2)).b.u != Long.MAX_VALUE) {
                throw new IllegalArgumentException("Next Schedule Time Override must be used with ExistingPeriodicWorkPolicyUPDATE (preferably) or KEEP");
            }
            String string = ((AbstractC8202uW2) list.get(i2)).a.toString();
            this.g.add(string);
            this.h.add(string);
        }
    }

    public static HashSet h(VV2 vv2) {
        HashSet hashSet = new HashSet();
        vv2.getClass();
        return hashSet;
    }

    public final RA0 g() {
        if (this.i) {
            Ki3 ki3W = Ki3.w();
            TextUtils.join(", ", this.g);
            ki3W.getClass();
        } else {
            RA0 ra0 = new RA0(1);
            this.c.k.a(new W60(this, ra0));
            this.j = ra0;
        }
        return this.j;
    }
}
