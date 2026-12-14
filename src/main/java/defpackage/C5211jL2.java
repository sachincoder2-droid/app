package defpackage;

import android.os.Build;
import android.util.Range;
import android.util.Size;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;

/* JADX INFO: renamed from: jL2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5211jL2 implements InterfaceC4677hL2 {
    public final InterfaceC4677hL2 O;
    public final Range P;
    public final Range Q;
    public final HashSet R;

    public C5211jL2(InterfaceC4677hL2 interfaceC4677hL2, Size size) {
        HashSet hashSet = new HashSet();
        this.R = hashSet;
        this.O = interfaceC4677hL2;
        int iA = interfaceC4677hL2.a();
        this.P = Range.create(Integer.valueOf(iA), Integer.valueOf(((int) Math.ceil(4096.0d / ((double) iA))) * iA));
        int iH = interfaceC4677hL2.h();
        this.Q = Range.create(Integer.valueOf(iH), Integer.valueOf(((int) Math.ceil(2160.0d / ((double) iH))) * iH));
        if (size != null) {
            hashSet.add(size);
        }
        List list = C5285jd1.a;
        hashSet.addAll(C5285jd1.a.contains(Build.MODEL.toLowerCase(Locale.US)) ? Collections.singleton(new Size(1920, 1080)) : Collections.emptySet());
    }

    @Override // defpackage.InterfaceC4677hL2
    public final int a() {
        return this.O.a();
    }

    @Override // defpackage.InterfaceC4677hL2
    public final Range c() {
        return this.O.c();
    }

    @Override // defpackage.InterfaceC4677hL2
    public final Range d(int i) {
        Integer numValueOf = Integer.valueOf(i);
        Range range = this.Q;
        boolean zContains = range.contains(numValueOf);
        InterfaceC4677hL2 interfaceC4677hL2 = this.O;
        Re3.b("Not supported height: " + i + " which is not in " + range + " or can not be divided by alignment " + interfaceC4677hL2.h(), zContains && i % interfaceC4677hL2.h() == 0);
        return this.P;
    }

    @Override // defpackage.InterfaceC4677hL2
    public final Range g(int i) {
        Integer numValueOf = Integer.valueOf(i);
        Range range = this.P;
        boolean zContains = range.contains(numValueOf);
        InterfaceC4677hL2 interfaceC4677hL2 = this.O;
        Re3.b("Not supported width: " + i + " which is not in " + range + " or can not be divided by alignment " + interfaceC4677hL2.a(), zContains && i % interfaceC4677hL2.a() == 0);
        return this.Q;
    }

    @Override // defpackage.InterfaceC4677hL2
    public final int h() {
        return this.O.h();
    }

    @Override // defpackage.InterfaceC4677hL2
    public final Range i() {
        return this.P;
    }

    @Override // defpackage.InterfaceC4677hL2
    public final boolean l(int i, int i2) {
        HashSet hashSet = this.R;
        if (!hashSet.isEmpty() && hashSet.contains(new Size(i, i2))) {
            return true;
        }
        if (this.P.contains(Integer.valueOf(i))) {
            if (this.Q.contains(Integer.valueOf(i2))) {
                InterfaceC4677hL2 interfaceC4677hL2 = this.O;
                if (i % interfaceC4677hL2.a() == 0 && i2 % interfaceC4677hL2.h() == 0) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // defpackage.InterfaceC4677hL2
    public final Range o() {
        return this.Q;
    }
}
