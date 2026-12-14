package defpackage;

import java.io.File;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class Q60 implements S60 {
    public final C7325rE1 a;
    public final File b;
    public final String c;

    public Q60(C7325rE1 c7325rE1, File file) {
        this.a = c7325rE1;
        this.b = file;
        this.c = "plain:" + c7325rE1.a + ":" + c7325rE1.g + ":" + new File(file, "bundle.json").lastModified();
    }

    @Override // defpackage.S60
    public final InterfaceC1551Ox1 a() {
        return this.a.e;
    }

    @Override // defpackage.S60
    public final String b() {
        return this.a.a;
    }

    @Override // defpackage.S60
    public final Set c() {
        return this.a.f;
    }

    @Override // defpackage.S60
    public final String d() {
        return this.c;
    }

    @Override // defpackage.S60
    public final P60 getEngine() {
        return this.a.d;
    }
}
