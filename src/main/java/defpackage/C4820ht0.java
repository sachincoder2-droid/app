package defpackage;

import org.json.JSONObject;

/* JADX INFO: renamed from: ht0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4820ht0 {
    public final int a;
    public final byte[] b;

    public C4820ht0(int i, byte[] bArr) {
        this.a = i;
        this.b = bArr;
    }

    public final String a() {
        return new String(this.b, SD.a);
    }

    public final JSONObject b() {
        Object nu1;
        try {
            nu1 = new JSONObject(a());
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (nu1 instanceof NU1) {
            nu1 = null;
        }
        return (JSONObject) nu1;
    }
}
