package com.meu.iptv

data class Canal(val nome: String, val url: String, val grupo: String)

object Canais {
    val lista = listOf(
        Canal("GLOBO 1", "http://aovivo.futeboltv.com:8081/live/18/chunks.m3u8?LISTASGLAU", "TV ABERTA"),
        Canal("GLOBO 2", "http://165.227.35.133/loadbalance/globo-sp/playlist.m3u8?pxAuth=Z5Uh6sh2qQMDyT5sRY4PNRuWJVnz8SXW", "TV ABERTA"),
        Canal("GLOBO NORDESTE", "http://165.227.40.28/loadbalance/bobonordeste/playlist.m3u8?pxAuth=weGfa8MZYh41EzMfz3iGt1w6R1LqWW8J", "TV ABERTA"),
        Canal("SBT", "http://ultra.widestream.io:8081/wideedge/ebardft/playlist.m3u8?wmsAuthSign=c2VydmVyX3RpbWU9Mi8yMi8yMDE4IDU6MzY6MjYgUE0maGFzaF92YWx1ZT00cmdlc2lqU1JtUTZNU0NVNytJRHpBPT0mdmFsaWRtaW51dGVzPTIw", "TV ABERTA"),
        Canal("RECORD", "http://ultra.widestream.io:8081/wideedge/fpmty5e/chunks.m3u8?nimblesessionid=933079&wmsAuthSign=c2VydmVyX3RpbWU9Mi8yMi8yMDE4IDQ6NTU6NDUgUE0maGFzaF92YWx1ZT11SU9sWVV2MUlJc3JJWG1UREZGRldnPT0mdmFsaWRtaW51dGVzPTIw", "TV ABERTA"),
        Canal("BAND", "http://ultra.widestream.io:8081/wideedge/pxsb6qk/chunks.m3u8?nimblesessionid=933367&wmsAuthSign=c2VydmVyX3RpbWU9Mi8yMi8yMDE4IDQ6NTg6MDQgUE0maGFzaF92YWx1ZT13V2NkTXZYRWdUa1M3RnR0VFQxQzl3PT0mdmFsaWRtaW51dGVzPTIw", "TV ABERTA"),
        Canal("REDE TV", "http://165.227.40.28/loadbalance/redetv/chunks.m3u8?pxAuth=eGBk7gqPVSZPXeJbbmg9UNCxDfICZgnb", "TV ABERTA"),
        Canal("TV CULTURA", "http://165.227.35.133/loadbalance/83597224752339757438/playlist.m3u8?pxAuth=bMtyvBuRRAH9Twjw6jo3Dnt0UMAwzsef", "TV ABERTA"),
        Canal("REDE VIDA", "http://159.89.19.208/loadbalance/25678218331642413539/playlist.m3u8?pxAuth=JMxG9b7FAgzxoAhyip9fv7AhnjaPIcMP", "TV ABERTA"),
        Canal("TV APARECIDA 1", "http://caikron.com.br:1935/tvaparecida/tvaparecida.stream/chunklist_w745850318.m3u8", "TV ABERTA"),
        Canal("TV APARECIDA 2", "http://caikron.com.br:1935/tvaparecida/tvaparecida.stream/chunklist_w900324240.m3u8", "TV ABERTA"),
        Canal("CANÇÃO NOVA", "http://tvajuhls-lh.akamaihd.net/i/tvdesk_1@147040/index_1080_av-p.m3u8?sd=10&rebase=on", "TV ABERTA"),
        Canal("HBO", "http://159.89.27.16/loadbalance/hbohd/playlist.m3u8?pxAuth=ta1rZBne1vXds2cTsMfuqGoMmW4oJcA0", "CANAL FILME"),
        Canal("HBO 2", "http://165.227.47.181/loadbalance/hbo2hd/playlist.m3u8?pxAuth=jsxLL7453lN0gsy6YJBh650agJOgNXHG", "CANAL FILME"),
        Canal("HBO 2 ALT", "http://139.59.134.101/loadbalance/hbo2hd/playlist.m3u8?pxAuth=HttHw6dMlV1ZYFVTArfeQ40Ljfiuoxo6", "CANAL FILME"),
        Canal("HBO FAMILY", "http://165.227.35.133/stream/PDDn5xDDxRkk8M3gSFsMgMicAny0JRsQ.m3u8", "CANAL FILME"),
        Canal("HBO SIGNATURE", "http://165.227.47.181/loadbalance/28347661835572978857/playlist.m3u8?pxAuth=RDUPbvcZ6zeby22YHLIehDMHiKvJsXOf", "CANAL FILME"),
        Canal("HBO SIGNATURE 2", "http://159.89.27.242/loadbalance/28347661835572978857/playlist.m3u8?pxAuth=JbdN5ztH6FVarMMtcsBCoNVLM6vEiIsr", "CANAL FILME"),
        Canal("HBO PLUS", "http://165.227.37.17/loadbalance/hboplus/playlist.m3u8?pxAuth=NtsKoKA28AHlJOpQU1clWHPVNwcvF0OB", "CANAL FILME"),
        Canal("HBO PLUS 2", "http://138.197.163.129/loadbalance/hboplus/playlist.m3u8?pxAuth=71Z9LXJmtv4E5uSQk2Wmj8FxToolaAUy", "CANAL FILME"),
        Canal("MAX", "http://165.227.47.36/loadbalance/maxhd/playlist.m3u8?pxAuth=EqtzkBi4q2YwLNMpNAMlOXDgtysNEckV", "CANAL FILME"),
        Canal("MAX 2", "http://159.89.19.208/loadbalance/maxhd/playlist.m3u8?pxAuth=WZUqwMGm1ceuuxoeHxB7dhjhKT06Yd2X", "CANAL FILME"),
        Canal("MAX UP", "http://165.227.37.17/loadbalance/maxup/playlist.m3u8?pxAuth=KarxzcMUH608MiwjrhEqL122fVBmok0G", "CANAL FILME"),
        Canal("MAX UP 2", "http://165.227.40.28/loadbalance/maxup/playlist.m3u8?pxAuth=yMVTKNigoCimdScn68NvUQH5luFl405Q", "CANAL FILME"),
        Canal("MAX PRIME", "http://165.227.37.17/loadbalance/maxprime/playlist.m3u8?pxAuth=umIXH8TiCLFFajrhFM4agUwnn6ypDw1p", "CANAL FILME"),
        Canal("TC FUN 1", "http://165.227.32.151/loadbalance/telecinefun/playlist.m3u8?pxAuth=Qfc1UzFInWiQw11vvgrpmfCUQE55CAmQ", "CANAL FILME"),
        Canal("TC FUN 2", "http://165.227.46.54/loadbalance/telecinefun/playlist.m3u8?pxAuth=XbvWw7Hbff5wVEMwljRNhfdG8koKRxsU", "CANAL FILME"),
        Canal("TC PIPOCA 1", "http://165.227.41.221/loadbalance/telecinepipoca/playlist.m3u8?pxAuth=CoI22gwKNnKA0Xrn8JmrXAopcFDInpOK", "CANAL FILME"),
        Canal("TC PIPOCA 2", "http://165.227.32.151/loadbalance/telecinepipoca/playlist.m3u8?pxAuth=RRmVaVLqj3E8rmvtjnzP2fzXml76cmQM", "CANAL FILME"),
        Canal("TC ACTION 1", "http://165.227.47.36/loadbalance/telecineaction/playlist.m3u8?pxAuth=XqDjBDHFBFaGbBVbrvzHL6BkbzQBN7Sc", "CANAL FILME"),
        Canal("TC ACTION 2", "http://165.227.173.68/loadbalance/telecineaction/playlist.m3u8?pxAuth=xBrgHheCjIXk7aoiK1XOro9rTDWIQAEw", "CANAL FILME"),
        Canal("TC TOUCH 1", "http://159.89.96.85/loadbalance/telecinetouch/playlist.m3u8?pxAuth=dkXOFxMW1YHLbfeeR8vRtOSBkeNZlLfx", "CANAL FILME"),
        Canal("TC TOUCH 2", "http://165.227.35.133/loadbalance/telecinetouch/playlist.m3u8?pxAuth=sZG5npXUEpbWvch8MUtdP2sUayeZVCe8", "CANAL FILME"),
        Canal("TC PREMIUM 1", "http://165.227.41.221/loadbalance/telecinepremium/playlist.m3u8?pxAuth=tFKiWTKAjF4UdLMIm2zGrg6tq8Q8gTjG", "CANAL FILME"),
        Canal("TC PREMIUM 2", "http://159.89.10.150/loadbalance/telecinepremium/playlist.m3u8?pxAuth=6kN4GYADTwQ1r0FEZL4THqXZQ10vNpTJ", "CANAL FILME")
    )
}
