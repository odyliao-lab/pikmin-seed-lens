#pragma once
#include <array>
#include <cstdint>
#include <string_view>

namespace seed_preview {
struct HookProfile {uint64_t rva;std::array<uint32_t,6> prefix;};
struct GameProfile {
    const char* version;uint64_t versionCode,elfSize;const char* elfSha;
    // Layout 2 moves the expedition detail fields used by the renderer.
    unsigned layout;
    HookProfile inventory,text,canvas,expedition,detail;
};
struct GameVersion {const char* name{};uint64_t code{};};
struct GameAlias {GameVersion package;const char* rendererVersion;};
struct ExpeditionDetailFields {uint16_t expedition,focused;};
inline constexpr ExpeditionDetailFields expedition_detail_fields(unsigned layout){
    switch(layout){
        case 1:return {0x1c0,0x1c8};
        case 2:return {0x1e0,0x1e8};
        default:return {};
    }
}
inline constexpr GameProfile game_profiles[]{
    {"156.0",1792142832,256261664,"b1a9781e8e7ddbdf984f6e3e90c7f753dd3ac149881fc9c14a46892eda6f6b5d",1,
     {0x669c4a4,{0xa9ba7bfd,0xa9016ffc,0xa90267fa,0xa9035ff8,0xa90457f6,0xa9054ff4}},
     {0x6e96ca0,{0xf81a0ffd,0xa9016ffe,0xa90267fa,0xa9035ff8,0xa90457f6,0xa9054ff4}},
     {0xe1031dc,{0xa9ba7bfd,0xa9016ffc,0xa90267fa,0xa9035ff8,0xa90457f6,0xa9054ff4}},
     {0x6070ac0,{0xd10103ff,0xa9015ffe,0xa90257f6,0xa9034ff4,0x9004a056,0xaa0203f5}},
     {0x607de08,{0xd102c3ff,0x6d0423e9,0xf9002bfe,0xa9066ffc,0xa90767fa,0xa9085ff8}}},
    {"156.1",1793076318,256384336,"97ef6650f73d99ca8c7ebbbdf2d059d0d41ea68c036fde05634003f6a052aefb",1,
     {0x66ab9cc,{0xa9ba7bfd,0xa9016ffc,0xa90267fa,0xa9035ff8,0xa90457f6,0xa9054ff4}},
     {0x6eaee6c,{0xf81a0ffd,0xa9016ffe,0xa90267fa,0xa9035ff8,0xa90457f6,0xa9054ff4}},
     {0xe11dd28,{0xa9ba7bfd,0xa9016ffc,0xa90267fa,0xa9035ff8,0xa90457f6,0xa9054ff4}},
     {0x6082dc8,{0xd10103ff,0xa9015ffe,0xa90257f6,0xa9034ff4,0x9004a0b6,0xaa0203f5}},
     {0x6090110,{0xd102c3ff,0x6d0423e9,0xf9002bfe,0xa9066ffc,0xa90767fa,0xa9085ff8}}},
    {"157.0",1793360009,257043464,"6c36ef78a6d1f45cf5b36c73761ed526226a081d981001b71608984afde246a5",1,
     {0x66f6730,{0xa9ba7bfd,0xa9016ffc,0xa90267fa,0xa9035ff8,0xa90457f6,0xa9054ff4}},
     {0x6f098e4,{0xf81a0ffd,0xa9016ffe,0xa90267fa,0xa9035ff8,0xa90457f6,0xa9054ff4}},
     {0xe1b5ba0,{0xa9ba7bfd,0xa9016ffc,0xa90267fa,0xa9035ff8,0xa90457f6,0xa9054ff4}},
     {0x60c92b4,{0xd10103ff,0xa9015ffe,0xa90257f6,0xa9034ff4,0xd004a376,0xaa0203f5}},
     {0x60d66c0,{0xd102c3ff,0x6d0423e9,0xf9002bfe,0xa9066ffc,0xa90767fa,0xa9085ff8}}},
    {"158.0",1794902053,270597504,"5b33562af4c4f1797076268186356f9a331fe50b20e29938bff215caf34cbddf",1,
     {0x6f299d8,{0xa9ba7bfd,0xa9016ffc,0xa90267fa,0xa9035ff8,0xa90457f6,0xa9054ff4}},
     {0x774b538,{0xa9ba7bfd,0xa9016ffc,0xa90267fa,0xa9035ff8,0xa90457f6,0xa9054ff4}},
     {0xede5ce4,{0xa9ba7bfd,0xa9016ffc,0xa90267fa,0xa9035ff8,0xa90457f6,0xa9054ff4}},
     {0x65f6854,{0xd10103ff,0xa9015ffe,0xa90257f6,0xa9034ff4,0xf004e176,0xaa0203f5}},
     {0x66037f0,{0xd102c3ff,0x6d0423e9,0xf9002bfe,0xa9066ffc,0xa90767fa,0xa9085ff8}}},
    {"159.0",1795997729,270963152,"6fb7fc21dce450b3f273bc51bfc5ae2d79b5b257a349381a5bc31d3b319bae26",2,
     {0x6f90aec,{0xa9ba7bfd,0xa9016ffc,0xa90267fa,0xa9035ff8,0xa90457f6,0xa9054ff4}},
     {0x77e39d4,{0xf81a0ffd,0xa9016ffe,0xa90267fa,0xa9035ff8,0xa90457f6,0xa9054ff4}},
     {0xee39b24,{0xa9ba7bfd,0xa9016ffc,0xa90267fa,0xa9035ff8,0xa90457f6,0xa9054ff4}},
     {0x6652500,{0xd10103ff,0xa9015ffe,0xa90257f6,0xa9034ff4,0x9004e176,0xaa0203f5}},
     {0x665fc00,{0xd102c3ff,0x6d0423e9,0xf9002bfe,0xa9066ffc,0xa90767fa,0xa9085ff8}}},
    {"159.1",1796101194,270963648,"affb0bd5d9dee84bf23b3c309b708ad9984b7bcaf6512fa0d25b09b64c5c2617",2,
     {0x6f90b04,{0xa9ba7bfd,0xa9016ffc,0xa90267fa,0xa9035ff8,0xa90457f6,0xa9054ff4}},
     {0x77e39ec,{0xf81a0ffd,0xa9016ffe,0xa90267fa,0xa9035ff8,0xa90457f6,0xa9054ff4}},
     {0xee39c58,{0xa9ba7bfd,0xa9016ffc,0xa90267fa,0xa9035ff8,0xa90457f6,0xa9054ff4}},
     {0x6652518,{0xd10103ff,0xa9015ffe,0xa90257f6,0xa9034ff4,0x9004e176,0xaa0203f5}},
     {0x665fc18,{0xd102c3ff,0x6d0423e9,0xf9002bfe,0xa9066ffc,0xa90767fa,0xa9085ff8}}},
    {"159.5",1796726485,270964160,"50f4c403aa2b97a2243a57b28bab838d4d83d67ad6421abc7345b449ad8172f0",2,
     {0x6f90c50,{0xa9ba7bfd,0xa9016ffc,0xa90267fa,0xa9035ff8,0xa90457f6,0xa9054ff4}},
     {0x77e3b30,{0xf81a0ffd,0xa9016ffe,0xa90267fa,0xa9035ff8,0xa90457f6,0xa9054ff4}},
     {0xee39d14,{0xa9ba7bfd,0xa9016ffc,0xa90267fa,0xa9035ff8,0xa90457f6,0xa9054ff4}},
     {0x665256c,{0xd10103ff,0xa9015ffe,0xa90257f6,0xa9034ff4,0x9004e176,0xaa0203f5}},
     {0x665fc6c,{0xd102c3ff,0x6d0423e9,0xf9002bfe,0xa9066ffc,0xa90767fa,0xa9085ff8}}},
};
// These exact package tuples share the reviewed ELF and metadata of a renderer.
inline constexpr GameAlias game_aliases[]{
    {{"158.1",1795053102},"158.0"},
};
template<class Matches>
GameVersion matching_game_version(const GameProfile& profile,Matches matches){
    if(matches(profile.version,profile.versionCode))return {profile.version,profile.versionCode};
    for(const auto& alias:game_aliases)
        if(std::string_view(profile.version)==alias.rendererVersion&&matches(alias.package.name,alias.package.code))
            return alias.package;
    return {};
}
inline const GameProfile* profile_for_digest(uint64_t size,std::string_view sha){
    for(const auto& p:game_profiles)if(p.elfSize==size&&sha==p.elfSha)return &p;
    return nullptr;
}
inline const GameProfile* profile_for_version(std::string_view version,uint64_t code){
    for(const auto& p:game_profiles){
        const auto match=matching_game_version(p,[&](const char* name,uint64_t candidate){return version==name&&code==candidate;});
        if(match.name)return &p;
    }
    return nullptr;
}
inline bool known_game_size(uint64_t size){for(const auto& p:game_profiles)if(p.elfSize==size)return true;return false;}
}
