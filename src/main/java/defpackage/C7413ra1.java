package defpackage;

import java.util.List;
import org.json.JSONObject;

/* JADX INFO: renamed from: ra1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7413ra1 implements FM2 {
    public final /* synthetic */ FM2 a;
    public final /* synthetic */ FM2 b;
    public final /* synthetic */ C3937eb1 c;
    public final /* synthetic */ H7 d;

    public C7413ra1(C9021xa1 c9021xa1, C3937eb1 c3937eb1, H7 h7) {
        this.b = c9021xa1;
        this.c = c3937eb1;
        this.d = h7;
        this.a = c9021xa1;
    }

    @Override // defpackage.FM2
    public final void a() {
        this.a.a();
    }

    @Override // defpackage.FM2
    public final void b(String str, String str2, JSONObject jSONObject) {
        this.a.b(str, str2, jSONObject);
    }

    @Override // defpackage.FM2
    public final void c(byte[] bArr) {
        this.a.c(bArr);
    }

    @Override // defpackage.FM2
    public final void d(long j) {
        this.a.d(j);
    }

    @Override // defpackage.FM2
    public final void e(long j, long j2) {
        this.a.e(j, j2);
    }

    @Override // defpackage.FM2
    public final void f(String str) {
        this.a.f(str);
    }

    @Override // defpackage.FM2
    public final void g(String str, boolean z) {
        this.a.g(str, z);
    }

    @Override // defpackage.FM2
    public final void h(long j) {
        this.a.h(j);
    }

    @Override // defpackage.FM2
    public final void i() {
        this.a.i();
    }

    @Override // defpackage.FM2
    public final void j(String str) {
        this.a.j(str);
    }

    @Override // defpackage.FM2
    public final void k() {
        C3937eb1 c3937eb1 = this.c;
        AO2 ao2 = c3937eb1.g0;
        C9021xa1 c9021xa1 = (C9021xa1) this.b;
        H7 h7 = this.d;
        if (ao2.h0(new C6610oa1(c3937eb1, c9021xa1, h7, 1))) {
            return;
        }
        c3937eb1.g0.N(new C6342na1(c9021xa1, h7, 2));
    }

    @Override // defpackage.FM2
    public final void l(List list) {
        this.a.l(list);
    }

    @Override // defpackage.FM2
    public final void m() {
        this.a.m();
    }

    @Override // defpackage.FM2
    public final void n(String str, List list, boolean z) {
        this.a.n(str, list, z);
    }

    @Override // defpackage.FM2
    public final void o(String str) {
        this.a.o(str);
    }

    @Override // defpackage.FM2
    public final void p(int i, long j, String str, boolean z) {
        this.a.p(i, j, str, z);
    }

    @Override // defpackage.FM2
    public final void q(String str) {
        this.a.q(str);
    }
}
