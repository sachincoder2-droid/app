package defpackage;

/* JADX INFO: renamed from: Df0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0335Df0 {
    public static final C0335Df0 b = new C0335Df0();
    public static final C0335Df0 c = new C0335Df0();
    public final C8266uk1 a = new C8266uk1(new InterfaceC0439Ef0[16]);

    public final boolean a(InterfaceC0139Bi0 interfaceC0139Bi0) {
        if (this == b) {
            throw new IllegalStateException("\n    Please check whether the focusRequester is FocusRequester.Cancel or FocusRequester.Default\n    before invoking any functions on the focusRequester.\n".toString());
        }
        if (this == c) {
            throw new IllegalStateException("\n    Please check whether the focusRequester is FocusRequester.Cancel or FocusRequester.Default\n    before invoking any functions on the focusRequester.\n".toString());
        }
        C8266uk1 c8266uk1 = this.a;
        if (!c8266uk1.m()) {
            throw new IllegalStateException("\n   FocusRequester is not initialized. Here are some possible fixes:\n\n   1. Remember the FocusRequester: val focusRequester = remember { FocusRequester() }\n   2. Did you forget to add a Modifier.focusRequester() ?\n   3. Are you attempting to request focus during composition? Focus requests should be made in\n   response to some event. Eg Modifier.clickable { focusRequester.requestFocus() }\n".toString());
        }
        int i = c8266uk1.Q;
        if (i <= 0) {
            return false;
        }
        Object[] objArr = c8266uk1.O;
        int i2 = 0;
        boolean z = false;
        do {
            AbstractC2902ai1 abstractC2902ai1 = ((AbstractC2902ai1) ((InterfaceC0439Ef0) objArr[i2])).O;
            if (!abstractC2902ai1.a0) {
                throw new IllegalStateException("visitChildren called on an unattached node".toString());
            }
            C8266uk1 c8266uk2 = new C8266uk1(new AbstractC2902ai1[16]);
            AbstractC2902ai1 abstractC2902ai2 = abstractC2902ai1.T;
            if (abstractC2902ai2 == null) {
                S03.a(c8266uk2, abstractC2902ai1);
            } else {
                c8266uk2.c(abstractC2902ai2);
            }
            while (c8266uk2.m()) {
                AbstractC2902ai1 abstractC2902ai1B = (AbstractC2902ai1) c8266uk2.o(c8266uk2.Q - 1);
                if ((abstractC2902ai1B.R & 1024) == 0) {
                    S03.a(c8266uk2, abstractC2902ai1B);
                } else {
                    while (abstractC2902ai1B != null) {
                        if ((abstractC2902ai1B.Q & 1024) != 0) {
                            C8266uk1 c8266uk3 = null;
                            while (abstractC2902ai1B != null) {
                                if (abstractC2902ai1B instanceof C0751Hf0) {
                                    C0751Hf0 c0751Hf0 = (C0751Hf0) abstractC2902ai1B;
                                    if (c0751Hf0.Q0().a ? ((Boolean) interfaceC0139Bi0.k(c0751Hf0)).booleanValue() : AbstractC6086mc3.n(c0751Hf0, 7, interfaceC0139Bi0)) {
                                        z = true;
                                        break;
                                    }
                                } else if (((abstractC2902ai1B.Q & 1024) != 0) && (abstractC2902ai1B instanceof AbstractC5260jY)) {
                                    int i3 = 0;
                                    for (AbstractC2902ai1 abstractC2902ai3 = ((AbstractC5260jY) abstractC2902ai1B).c0; abstractC2902ai3 != null; abstractC2902ai3 = abstractC2902ai3.T) {
                                        if ((abstractC2902ai3.Q & 1024) != 0) {
                                            i3++;
                                            if (i3 == 1) {
                                                abstractC2902ai1B = abstractC2902ai3;
                                            } else {
                                                if (c8266uk3 == null) {
                                                    c8266uk3 = new C8266uk1(new AbstractC2902ai1[16]);
                                                }
                                                if (abstractC2902ai1B != null) {
                                                    c8266uk3.c(abstractC2902ai1B);
                                                    abstractC2902ai1B = null;
                                                }
                                                c8266uk3.c(abstractC2902ai3);
                                            }
                                        }
                                    }
                                    if (i3 == 1) {
                                    }
                                }
                                abstractC2902ai1B = S03.b(c8266uk3);
                            }
                            break;
                        }
                        abstractC2902ai1B = abstractC2902ai1B.T;
                    }
                }
            }
            i2++;
        } while (i2 < i);
        return z;
    }

    public final void b() {
        a(Z80.q0);
    }
}
