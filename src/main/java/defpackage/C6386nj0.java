package defpackage;

import android.content.Context;
import android.media.AudioAttributes;
import android.media.SoundPool;
import com.getmaya.android.R;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.util.concurrent.atomic.AtomicIntegerArray;

/* JADX INFO: renamed from: nj0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6386nj0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ Context S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6386nj0(Context context, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = context;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        C6386nj0 c6386nj0 = (C6386nj0) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        c6386nj0.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C6386nj0(this.S, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        int i;
        Gg3.i(obj);
        try {
            C2544Yl2 c2544Yl2 = C7190qj0.i;
            Boolean boolValueOf = Boolean.valueOf(this.S.getSharedPreferences("games_sound", 0).getBoolean("games_sound_on", true));
            c2544Yl2.getClass();
            c2544Yl2.j(null, boolValueOf);
            SoundPool soundPoolBuild = new SoundPool.Builder().setMaxStreams(6).setAudioAttributes(new AudioAttributes.Builder().setUsage(14).setContentType(4).build()).build();
            soundPoolBuild.setOnLoadCompleteListener(new C6118mj0());
            C7190qj0.d = soundPoolBuild;
            C5954m70 c5954m70 = EnumC8377v92.q0;
            c5954m70.getClass();
            C2974b0 c2974b0 = new C2974b0(c5954m70, 0);
            while (c2974b0.hasNext()) {
                EnumC8377v92 enumC8377v92 = (EnumC8377v92) c2974b0.next();
                AtomicIntegerArray atomicIntegerArray = C7190qj0.e;
                int iOrdinal = enumC8377v92.ordinal();
                Context context = this.S;
                switch (enumC8377v92.ordinal()) {
                    case 0:
                        i = R.raw.sfx_chess_move;
                        continue;
                        atomicIntegerArray.set(iOrdinal, soundPoolBuild.load(context, i, 1));
                        break;
                    case 1:
                        i = R.raw.sfx_chess_capture;
                        continue;
                        atomicIntegerArray.set(iOrdinal, soundPoolBuild.load(context, i, 1));
                        break;
                    case 2:
                        i = R.raw.sfx_chess_castle;
                        continue;
                        atomicIntegerArray.set(iOrdinal, soundPoolBuild.load(context, i, 1));
                        break;
                    case 3:
                        i = R.raw.sfx_chess_check;
                        continue;
                        atomicIntegerArray.set(iOrdinal, soundPoolBuild.load(context, i, 1));
                        break;
                    case 4:
                        i = R.raw.sfx_dice_roll;
                        continue;
                        atomicIntegerArray.set(iOrdinal, soundPoolBuild.load(context, i, 1));
                        break;
                    case 5:
                        i = R.raw.sfx_dice_six;
                        continue;
                        atomicIntegerArray.set(iOrdinal, soundPoolBuild.load(context, i, 1));
                        break;
                    case 6:
                        i = R.raw.sfx_token_step;
                        continue;
                        atomicIntegerArray.set(iOrdinal, soundPoolBuild.load(context, i, 1));
                        break;
                    case 7:
                        i = R.raw.sfx_ludo_cut;
                        continue;
                        atomicIntegerArray.set(iOrdinal, soundPoolBuild.load(context, i, 1));
                        break;
                    case 8:
                        i = R.raw.sfx_token_home;
                        continue;
                        atomicIntegerArray.set(iOrdinal, soundPoolBuild.load(context, i, 1));
                        break;
                    case 9:
                        i = R.raw.sfx_snake_bite;
                        continue;
                        atomicIntegerArray.set(iOrdinal, soundPoolBuild.load(context, i, 1));
                        break;
                    case 10:
                        i = R.raw.sfx_ladder_climb;
                        continue;
                        atomicIntegerArray.set(iOrdinal, soundPoolBuild.load(context, i, 1));
                        break;
                    case 11:
                        i = R.raw.sfx_carrom_strike;
                        continue;
                        atomicIntegerArray.set(iOrdinal, soundPoolBuild.load(context, i, 1));
                        break;
                    case 12:
                        i = R.raw.sfx_carrom_clack;
                        continue;
                        atomicIntegerArray.set(iOrdinal, soundPoolBuild.load(context, i, 1));
                        break;
                    case TYPE_UINT32_VALUE:
                        i = R.raw.sfx_carrom_wall;
                        continue;
                        atomicIntegerArray.set(iOrdinal, soundPoolBuild.load(context, i, 1));
                        break;
                    case TYPE_ENUM_VALUE:
                        i = R.raw.sfx_carrom_pocket;
                        continue;
                        atomicIntegerArray.set(iOrdinal, soundPoolBuild.load(context, i, 1));
                        break;
                    case TYPE_SFIXED32_VALUE:
                        i = R.raw.sfx_queen_pocket;
                        continue;
                        atomicIntegerArray.set(iOrdinal, soundPoolBuild.load(context, i, 1));
                        break;
                    case 16:
                        i = R.raw.sfx_foul;
                        continue;
                        atomicIntegerArray.set(iOrdinal, soundPoolBuild.load(context, i, 1));
                        break;
                    case TYPE_SINT32_VALUE:
                        i = R.raw.sfx_win;
                        continue;
                        atomicIntegerArray.set(iOrdinal, soundPoolBuild.load(context, i, 1));
                        break;
                    case TYPE_SINT64_VALUE:
                        i = R.raw.sfx_lose;
                        continue;
                        atomicIntegerArray.set(iOrdinal, soundPoolBuild.load(context, i, 1));
                        break;
                    case Base64.Encoder.LINE_GROUPS /* 19 */:
                        i = R.raw.sfx_draw;
                        continue;
                        atomicIntegerArray.set(iOrdinal, soundPoolBuild.load(context, i, 1));
                        break;
                    case 20:
                        i = R.raw.sfx_match_found;
                        continue;
                        atomicIntegerArray.set(iOrdinal, soundPoolBuild.load(context, i, 1));
                        break;
                    case 21:
                        i = R.raw.sfx_turn_ping;
                        continue;
                        atomicIntegerArray.set(iOrdinal, soundPoolBuild.load(context, i, 1));
                        break;
                    case 22:
                        i = R.raw.sfx_msg_pop;
                        continue;
                        atomicIntegerArray.set(iOrdinal, soundPoolBuild.load(context, i, 1));
                        break;
                    case 23:
                        i = R.raw.sfx_button_tap;
                        continue;
                        atomicIntegerArray.set(iOrdinal, soundPoolBuild.load(context, i, 1));
                        break;
                    case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                        i = R.raw.sfx_count_tick;
                        continue;
                        atomicIntegerArray.set(iOrdinal, soundPoolBuild.load(context, i, 1));
                        break;
                    case 25:
                        i = R.raw.sfx_count_go;
                        continue;
                        atomicIntegerArray.set(iOrdinal, soundPoolBuild.load(context, i, 1));
                        break;
                    default:
                        throw new C6288nN();
                }
                C7190qj0 c7190qj0 = C7190qj0.a;
                C7190qj0.d = null;
                C7190qj0.c.set(false);
                return UG2.a;
            }
        } catch (Throwable unused) {
            C7190qj0 c7190qj1 = C7190qj0.a;
            C7190qj0.d = null;
            C7190qj0.c.set(false);
        }
        return UG2.a;
    }
}
