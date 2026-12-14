package defpackage;

import java.util.HashMap;

/* JADX INFO: renamed from: hc0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4745hc0 extends DX1 {
    public final HashMap S = new HashMap();

    @Override // defpackage.DX1
    public final AX1 d(Object obj) {
        return (AX1) this.S.get(obj);
    }

    @Override // defpackage.DX1
    public final Object e(Object obj) {
        Object objE = super.e(obj);
        this.S.remove(obj);
        return objE;
    }

    public final Object f(Object obj, Object obj2) {
        AX1 ax1D = d(obj);
        if (ax1D != null) {
            return ax1D.P;
        }
        HashMap map = this.S;
        AX1 ax1 = new AX1(obj, obj2);
        this.R++;
        AX1 ax2 = this.P;
        if (ax2 == null) {
            this.O = ax1;
            this.P = ax1;
        } else {
            ax2.Q = ax1;
            ax1.R = ax2;
            this.P = ax1;
        }
        map.put(obj, ax1);
        return null;
    }
}
