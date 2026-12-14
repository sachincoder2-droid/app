package defpackage;

import java.util.Arrays;

/* JADX INFO: renamed from: eZ2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3929eZ2 extends AbstractC9613zm0 {
    public static final NY i = new NY("ClientTelemetry.API", new C9550zY2(2), new Rg3(18));
    public static final NY j = new NY("ModuleInstall.API", new C9550zY2(3), new Rg3(18));

    public C8795wi3 c(InterfaceC6167mv1... interfaceC6167mv1Arr) {
        Je3.c("Please provide at least one OptionalModuleApi.", interfaceC6167mv1Arr.length > 0);
        for (InterfaceC6167mv1 interfaceC6167mv1 : interfaceC6167mv1Arr) {
            Je3.i(interfaceC6167mv1, "Requested API must not be null.");
        }
        C9039xe c9039xeA = C9039xe.a(Arrays.asList(interfaceC6167mv1Arr), false);
        if (c9039xeA.O.isEmpty()) {
            return W83.k(new C5043ii1(true, 0));
        }
        C6137mo c6137mo = new C6137mo();
        c6137mo.S = new C7958tc0[]{A73.a};
        c6137mo.Q = 27301;
        c6137mo.P = false;
        c6137mo.R = new C1563Pa1(this, c9039xeA);
        return b(0, c6137mo.b());
    }

    public C8795wi3 d(C5636kw2 c5636kw2) {
        C6137mo c6137mo = new C6137mo();
        c6137mo.Q = 0;
        c6137mo.S = new C7958tc0[]{AbstractC9172y73.a};
        c6137mo.P = false;
        c6137mo.R = new C2659Zo1(c5636kw2, 14);
        return b(2, c6137mo.b());
    }
}
