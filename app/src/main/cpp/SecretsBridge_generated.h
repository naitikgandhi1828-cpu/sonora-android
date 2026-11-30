// fp:d9a427c78ac9a0d935523b18275194f9bd8df1f5b8520a408dbad7e96e26c739
#pragma once
#include <cstddef>
#include <cstdint>

constexpr char EXPECTED_CERT_PREFIX[] = "8260fea2cf859efe30f52e034d55660687e79ed974cda81bd7c007525159ab2d";

static const uint8_t CLIENT_SECRET_SALT[16] = {0};
static constexpr size_t CLIENT_SECRET_TOTAL_LEN = 0;
static constexpr int CLIENT_SECRET_FRAGMENT_COUNT = 0;
struct Fragment { const uint8_t* data; uint8_t len; uint8_t mask; };
static const Fragment CLIENT_SECRET_FRAGMENTS[] = { {nullptr, 0, 0} };
