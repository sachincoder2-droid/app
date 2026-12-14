package defpackage;

import java.io.File;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class R60 implements S60 {
    public final A12 a;
    public final File b;
    public final InterfaceC0720Gx1 c;
    public final InterfaceC0139Bi0 d;
    public final String e;

    public R60(A12 a12, File file, InterfaceC0720Gx1 interfaceC0720Gx1, InterfaceC0139Bi0 interfaceC0139Bi0) {
        this.a = a12;
        this.b = file;
        this.c = interfaceC0720Gx1;
        this.d = interfaceC0139Bi0;
        this.e = "sealed:" + a12.a + ":" + a12.h;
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
        return this.a.g;
    }

    @Override // defpackage.S60
    public final String d() {
        return this.e;
    }

    @Override // defpackage.S60
    public final P60 getEngine() {
        return this.a.d;
    }
}
