import React, { createContext, useContext, useState } from 'react';

const WatchlistContext = createContext();

export const WatchlistProvider = ({ children }) => {
  const [watchlistIds, setWatchlistIds] = useState(new Set(['923a7818-4b75-4b71-9500-977d8e4ad238']));
  const [emdBalance, setEmdBalance] = useState(5000.00);

  const toggleWatchlist = (lotId) => {
    setWatchlistIds((prev) => {
      const next = new Set(prev);
      if (next.has(lotId)) {
        next.delete(lotId);
      } else {
        next.add(lotId);
      }
      return next;
    });
  };

  const isWatchlisted = (lotId) => watchlistIds.has(lotId);

  return (
    <WatchlistContext.Provider value={{ watchlistIds, watchlistCount: watchlistIds.size, toggleWatchlist, isWatchlisted, emdBalance, setEmdBalance }}>
      {children}
    </WatchlistContext.Provider>
  );
};

export const useWatchlist = () => useContext(WatchlistContext);
