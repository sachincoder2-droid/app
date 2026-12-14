package defpackage;

/* JADX INFO: renamed from: hd3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C4753hd3 implements LM1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ WE2 b;

    public /* synthetic */ C4753hd3(XE2 xe2, int i) {
        this.a = i;
        this.b = xe2;
    }

    @Override // defpackage.LM1
    public final Object get() {
        switch (this.a) {
            case 0:
                return ((XE2) this.b).a("FIREBASE_ML_SDK", new B60("json"), Rg3.g0);
            case 1:
                return ((XE2) this.b).a("FIREBASE_ML_SDK", new B60("proto"), C8770wd3.m0);
            case 2:
                return ((XE2) this.b).a("FIREBASE_ML_SDK", new B60("json"), new C8128uE0());
            default:
                return ((XE2) this.b).a("FIREBASE_ML_SDK", new B60("proto"), new C7592sE0());
        }
    }
}
