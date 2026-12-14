package defpackage;

import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public abstract class X03 {
    public static final int[] a = new int[2];

    public static String a(EnumC3412cd1 enumC3412cd1) {
        int iOrdinal = enumC3412cd1.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal != 1) {
                if (iOrdinal != 2) {
                    if (iOrdinal == 3 || iOrdinal == 4) {
                        return "Abhi koi gaana ya video chal hi nahi raha, isliye track badalne ko kuch nahi hai. Pehle play_song ya youtube_search_and_play se kuch chalao.";
                    }
                    if (iOrdinal != 5) {
                        throw new C6288nN();
                    }
                }
            }
            return "Abhi kuch baj hi nahi raha — pause/band karne ko kuch nahi hai.";
        }
        return "Koi player active nahi hai jo resume ho sake — kuch chala NAHI. User ne gaane ka naam liya ho to play_song se chalao; sirf 'gaana chalao/bajao' kaha ho to play_favorite_song.";
    }

    public static String b(String str) {
        String lowerCase = str.toLowerCase(Locale.ROOT);
        if (((AbstractC5868ln2.x(lowerCase, "insta", false) || "ig".equals(AbstractC5868ln2.s0(lowerCase).toString())) && (AbstractC5868ln2.x(lowerCase, "fb", false) || AbstractC5868ln2.x(lowerCase, "face", false) || AbstractC5868ln2.x(lowerCase, "dono", false) || AbstractC5868ln2.x(lowerCase, "both", false))) || AbstractC5868ln2.x(lowerCase, "both", false) || AbstractC5868ln2.x(lowerCase, "dono", false)) {
            return "both";
        }
        return (AbstractC5868ln2.x(lowerCase, "face", false) || AbstractC5868ln2.x(lowerCase, "fb", false)) ? "facebook" : "instagram";
    }

    public static P63 c(EnumC3412cd1 enumC3412cd1, boolean z, boolean z2) {
        int iOrdinal = enumC3412cd1.ordinal();
        if (iOrdinal == 0) {
            return z2 ? new C3680dd1("Chala diya ▶") : new C3947ed1(a(EnumC3412cd1.O));
        }
        if (iOrdinal == 1) {
            return !z2 ? new C3680dd1("Pause kar diya ⏸") : new C4215fd1("Pause ka key bheja, par player abhi bhi baj raha hai — app ne shayad maana nahi. Dobara bolo ya app me pause karo.");
        }
        if (iOrdinal != 2) {
            if (iOrdinal == 3) {
                return z2 ? new C3680dd1("Agla track laga diya ⏭") : new C4215fd1("Next ka key bheja, par ab kuch baj nahi raha — player ne shayad list khatam kar di.");
            }
            if (iOrdinal == 4) {
                return z2 ? new C3680dd1("Pichhla track laga diya ⏮") : new C4215fd1("Previous ka key bheja, par ab kuch baj nahi raha.");
            }
            if (iOrdinal == 5) {
                return !z2 ? new C3680dd1("Band kar diya ⏹") : new C4215fd1("Stop ka key bheja, par player abhi bhi baj raha hai. Dobara bolo ya app me band karo.");
            }
            throw new C6288nN();
        }
        if (z && !z2) {
            return new C3680dd1("Pause kar diya ⏸");
        }
        if (z || !z2) {
            return z ? new C4215fd1("Play/pause bheja, par player abhi bhi baj raha hai — pause hua ya nahi, pakka nahi. Chahiye to action='pause' ke saath dobara bolo.") : new C3947ed1(a(EnumC3412cd1.Q));
        }
        return new C3680dd1("Chala diya ▶");
    }
}
