package defpackage;

import com.getmaya.android.R;

/* JADX INFO: renamed from: mF0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5989mF0 {
    public static final C5989mF0 a = new C5989mF0();

    public static C5453kF0 a(CG2 cg2, InterfaceC0850Ie interfaceC0850Ie) {
        if (interfaceC0850Ie instanceof C0642Ge) {
            return new C5453kF0(EnumC5721lF0.OK, 1, cg2.a(new Object[0], R.string.system_keycheck_ok));
        }
        if (interfaceC0850Ie instanceof C0330De) {
            return ((C0330De) interfaceC0850Ie).b ? new C5453kF0(EnumC5721lF0.WRONG_TEXT, 2, cg2.a(new Object[0], R.string.system_keycheck_wrong_text)) : new C5453kF0(EnumC5721lF0.REJECTED, 2, cg2.a(new Object[0], R.string.system_keycheck_rejected));
        }
        if (interfaceC0850Ie instanceof C0538Fe) {
            return new C5453kF0(EnumC5721lF0.NOT_ALLOWED, 2, cg2.a(new Object[0], R.string.system_keycheck_not_allowed));
        }
        if (interfaceC0850Ie instanceof C0434Ee) {
            return new C5453kF0(EnumC5721lF0.NO_INTERNET, 3, cg2.a(new Object[0], R.string.system_keycheck_no_internet));
        }
        if (!(interfaceC0850Ie instanceof C0746He)) {
            throw new C6288nN();
        }
        int i = ((C0746He) interfaceC0850Ie).a;
        if (i == 429) {
            return new C5453kF0(EnumC5721lF0.BUSY, 3, cg2.a(new Object[0], R.string.system_keycheck_busy));
        }
        EnumC5721lF0 enumC5721lF0 = EnumC5721lF0.UNKNOWN;
        return i > 0 ? new C5453kF0(enumC5721lF0, 3, cg2.a(new Object[]{String.valueOf(i)}, R.string.system_keycheck_unknown)) : new C5453kF0(enumC5721lF0, 3, cg2.a(new Object[0], R.string.system_keycheck_unfinished));
    }
}
