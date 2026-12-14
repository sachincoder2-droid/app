package defpackage;

import com.getmaya.android.R;

/* JADX INFO: loaded from: classes.dex */
public abstract class D73 {
    public static final Object a = new Object();
    public static boolean b;
    public static int c;
    public static C6986pz0 d;
    public static C6986pz0 e;

    public static int a(AbstractC0493Es2 abstractC0493Es2) {
        if (AbstractC2894ag3.b(abstractC0493Es2, C8031ts2.b)) {
            return R.string.system_tapsend_reason_nfc_off;
        }
        if (AbstractC2894ag3.b(abstractC0493Es2, C8299us2.b)) {
            return R.string.system_tapsend_reason_no_nfc;
        }
        if (AbstractC2894ag3.b(abstractC0493Es2, C8835ws2.b)) {
            return R.string.system_tapsend_reason_other_silent;
        }
        if (abstractC0493Es2 instanceof C8567vs2) {
            int iC = AbstractC0094Ax.C(((C8567vs2) abstractC0493Es2).b);
            if (iC == 0) {
                return R.string.system_tapsend_reason_other_unknown;
            }
            if (iC == 1) {
                return R.string.system_tapsend_reason_other_receive_off;
            }
            if (iC == 2) {
                return R.string.system_tapsend_reason_other_old;
            }
            if (iC == 3) {
                return R.string.system_tapsend_reason_other_no_p2p;
            }
            if (iC == 4) {
                return R.string.system_tapsend_reason_other_notifications;
            }
            if (iC == 5) {
                return R.string.system_tapsend_reason_other_version;
            }
            throw new C6288nN();
        }
        if (AbstractC2894ag3.b(abstractC0493Es2, C5888ls2.b)) {
            return R.string.system_tapsend_reason_busy_other;
        }
        if (AbstractC2894ag3.b(abstractC0493Es2, C9639zs2.b)) {
            return R.string.system_tapsend_reason_rejected;
        }
        if (AbstractC2894ag3.b(abstractC0493Es2, C5085is2.b)) {
            return R.string.system_tapsend_reason_accept_timeout;
        }
        if (AbstractC2894ag3.b(abstractC0493Es2, C0389Ds2.b)) {
            return R.string.system_tapsend_reason_wifi_off;
        }
        if (AbstractC2894ag3.b(abstractC0493Es2, C7495rs2.b)) {
            return R.string.system_tapsend_reason_location_off;
        }
        if (abstractC0493Es2 instanceof C9371ys2) {
            String str = ((C9371ys2) abstractC0493Es2).b;
            if (AbstractC2894ag3.b(str, "android.permission.POST_NOTIFICATIONS")) {
                return R.string.system_tapsend_reason_permission_notifications;
            }
            return AbstractC2894ag3.b(str, "android.permission.ACCESS_FINE_LOCATION") ? R.string.system_tapsend_reason_permission_location : R.string.system_tapsend_reason_permission_nearby;
        }
        if (AbstractC2894ag3.b(abstractC0493Es2, C9103xs2.b)) {
            return R.string.system_tapsend_reason_p2p_unsupported;
        }
        if (AbstractC2894ag3.b(abstractC0493Es2, C5352js2.b)) {
            return R.string.system_tapsend_reason_api_too_old;
        }
        if (AbstractC2894ag3.b(abstractC0493Es2, C6960ps2.b)) {
            return R.string.system_tapsend_reason_group_failed;
        }
        if (AbstractC2894ag3.b(abstractC0493Es2, C7228qs2.b)) {
            return R.string.system_tapsend_reason_join_failed;
        }
        if (AbstractC2894ag3.b(abstractC0493Es2, C6424ns2.b)) {
            return R.string.system_tapsend_reason_connect_failed;
        }
        if (AbstractC2894ag3.b(abstractC0493Es2, C5620ks2.b)) {
            return R.string.system_tapsend_reason_auth_failed;
        }
        if (AbstractC2894ag3.b(abstractC0493Es2, C0285Cs2.b)) {
            return R.string.system_tapsend_reason_verify_failed;
        }
        if (AbstractC2894ag3.b(abstractC0493Es2, C0181Bs2.b)) {
            return R.string.system_tapsend_reason_storage_full_self;
        }
        if (AbstractC2894ag3.b(abstractC0493Es2, C6156ms2.b)) {
            return R.string.system_tapsend_reason_cancelled;
        }
        if (AbstractC2894ag3.b(abstractC0493Es2, C7763ss2.b)) {
            return R.string.system_tapsend_reason_lost_midway;
        }
        if (AbstractC2894ag3.b(abstractC0493Es2, C6692os2.b)) {
            return R.string.system_tapsend_reason_file_unreadable;
        }
        if (AbstractC2894ag3.b(abstractC0493Es2, C0077As2.b)) {
            return R.string.system_tapsend_reason_save_failed;
        }
        throw new C6288nN();
    }

    public static int b(AbstractC0493Es2 abstractC0493Es2) {
        if (abstractC0493Es2.equals(C5888ls2.b)) {
            return R.string.system_tapsend_reason_busy_self;
        }
        if (abstractC0493Es2.equals(C0181Bs2.b)) {
            return R.string.system_tapsend_reason_storage_full_self;
        }
        if (abstractC0493Es2.equals(C5085is2.b)) {
            return R.string.system_tapsend_offer_expired;
        }
        return abstractC0493Es2.equals(C7228qs2.b) ? R.string.system_tapsend_reason_sender_never_came : a(abstractC0493Es2);
    }

    public static int c(AbstractC0493Es2 abstractC0493Es2) {
        if (abstractC0493Es2.equals(C5888ls2.b)) {
            return R.string.system_tapsend_reason_busy_other;
        }
        if (abstractC0493Es2.equals(C0181Bs2.b)) {
            return R.string.system_tapsend_reason_storage_full_other;
        }
        return abstractC0493Es2.equals(C5085is2.b) ? R.string.system_tapsend_reason_accept_timeout : a(abstractC0493Es2);
    }
}
